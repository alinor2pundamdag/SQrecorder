package com.alinor.sqrecorder.ui

import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/** Archive import/export uses SAF and rejects traversal and overwrite attempts. */
class BackupRestoreActivity : ComponentActivity() {
    private lateinit var status: TextView

    private val create = registerForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri: Uri? ->
        uri?.let(::backup)
    }
    private val open = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let(::restore)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }
        status = TextView(this)
        root.addView(status)
        root.addView(Button(this).apply {
            text = "Create backup"
            setOnClickListener { create.launch("sqrecorder-backup.zip") }
        })
        root.addView(Button(this).apply {
            text = "Restore backup"
            setOnClickListener { open.launch(arrayOf("application/zip")) }
        })
        setContentView(root)
    }

    private fun backup(uri: Uri) {
        try {
            val recordings = File(filesDir, "recordings")
            val output = contentResolver.openOutputStream(uri)
                ?: throw IllegalStateException("Backup output stream unavailable")
            ZipOutputStream(output).use { zip ->
                if (recordings.exists()) {
                    recordings.walkTopDown().filter { it.isFile }.forEach { file ->
                        zip.putNextEntry(ZipEntry("recordings/" + file.relativeTo(recordings).path))
                        file.inputStream().use { it.copyTo(zip) }
                        zip.closeEntry()
                    }
                }
            }
            status.text = "Backup archive written"
        } catch (failure: Exception) {
            status.text = "Backup failed: ${failure.message}"
        }
    }

    private fun restore(uri: Uri) {
        val stage = File(cacheDir, "restore-${System.nanoTime()}")
        try {
            require(stage.mkdirs()) { "Cannot create restore staging directory" }
            var totalBytes = 0L
            val input = contentResolver.openInputStream(uri)
                ?: throw IllegalStateException("Backup input stream unavailable")
            ZipInputStream(input).use { zip ->
                while (true) {
                    val entry = zip.nextEntry ?: break
                    val normalized = entry.name.replace('\\\\', '/')
                    require(
                        !normalized.startsWith("/") &&
                            !normalized.split('/').contains("..") &&
                            normalized.startsWith("recordings/"),
                    ) { "Unsafe archive path" }
                    if (!entry.isDirectory) {
                        val destination = File(stage, normalized.removePrefix("recordings/"))
                        require(destination.canonicalPath.startsWith(stage.canonicalPath + File.separator)) {
                            "Archive path escapes staging directory"
                        }
                        destination.parentFile?.mkdirs()
                        destination.outputStream().use { sink ->
                            val buffer = ByteArray(32 * 1024)
                            while (true) {
                                val count = zip.read(buffer)
                                if (count < 0) break
                                totalBytes += count
                                require(totalBytes <= 512L * 1024 * 1024) {
                                    "Backup exceeds 512 MiB restore limit"
                                }
                                sink.write(buffer, 0, count)
                            }
                        }
                    }
                    zip.closeEntry()
                }
            }

            val target = File(filesDir, "recordings")
            require(target.exists() || target.mkdirs()) { "Cannot create recordings directory" }
            stage.walkTopDown().filter { it.isFile }.forEach { file ->
                val destination = File(target, file.relativeTo(stage).path)
                destination.parentFile?.mkdirs()
                require(!destination.exists()) { "Restore refuses overwrite: ${destination.name}" }
                check(file.renameTo(destination) || file.copyTo(destination).exists()) {
                    "Cannot import ${destination.name}"
                }
            }
            status.text = "Restore validated; imported files without overwrite"
        } catch (failure: Exception) {
            status.text = "Restore rejected; staged data retained: ${failure.message}"
        }
    }
}
