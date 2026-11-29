package com.alinor.sqrecorder.vault

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.CipherInputStream
import javax.crypto.CipherOutputStream
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * File-level AES-256-GCM encryption with a non-exportable Android Keystore key.
 * The stored format is magic(8) || nonce(12) || ciphertext || GCM tag(16).
 */
public class VaultManager(
    private val keyAlias: String = DEFAULT_KEY_ALIAS,
) {
    init {
        require(keyAlias.isNotBlank()) { "keyAlias must not be blank" }
    }

    /** Creates the key once; subsequent calls return the existing Keystore key. */
    public fun generateKey(): SecretKey {
        val store = keyStore()
        val existing = store.getKey(keyAlias, null) as? SecretKey
        if (existing != null) return existing

        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEYSTORE).apply {
            init(
                KeyGenParameterSpec.Builder(
                    keyAlias,
                    KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
                )
                    .setKeySize(256)
                    .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setRandomizedEncryptionRequired(true)
                    .build(),
            )
        }.generateKey()
    }

    /** Encrypts to a temporary sibling and publishes only after GCM finalization succeeds. */
    public fun encryptFile(input: File, output: File): File {
        require(input.isFile) { "Input file does not exist" }
        require(input.canonicalFile != output.canonicalFile) { "Input and output must differ" }
        val key = generateKey()
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, key)
        cipher.updateAAD(MAGIC)
        val nonce = cipher.iv
        require(nonce.size == NONCE_BYTES) { "Unexpected GCM nonce size" }

        val temporary = temporarySibling(output)
        try {
            FileInputStream(input).use { source ->
                FileOutputStream(temporary).use { raw ->
                    raw.write(MAGIC)
                    raw.write(nonce)
                    CipherOutputStream(raw, cipher).use { encrypted ->
                        source.copyTo(encrypted, BUFFER_SIZE)
                    }
                }
            }
            publish(temporary, output)
            return output
        } catch (failure: Exception) {
            temporary.delete()
            throw IOException("AES-GCM file encryption failed", failure)
        } finally {
            nonce.fill(0)
        }
    }

    /** Authenticates the entire GCM stream before publishing the plaintext destination. */
    public fun decryptFile(input: File, output: File): File {
        require(input.isFile) { "Encrypted input file does not exist" }
        require(input.canonicalFile != output.canonicalFile) { "Input and output must differ" }
        val temporary = temporarySibling(output)
        try {
            FileInputStream(input).use { source ->
                val header = ByteArray(HEADER_BYTES)
                readFully(source, header)
                if (!header.copyOfRange(0, MAGIC.size).contentEquals(MAGIC)) {
                    throw IOException("Unsupported encrypted file header")
                }
                val nonce = header.copyOfRange(MAGIC.size, HEADER_BYTES)
                val cipher = Cipher.getInstance(TRANSFORMATION)
                cipher.init(
                    Cipher.DECRYPT_MODE,
                    generateKey(),
                    GCMParameterSpec(TAG_BITS, nonce),
                )
                cipher.updateAAD(MAGIC)
                nonce.fill(0)
                header.fill(0)
                CipherInputStream(source, cipher).use { decrypted ->
                    FileOutputStream(temporary).use { destination ->
                        decrypted.copyTo(destination, BUFFER_SIZE)
                    }
                }
            }
            publish(temporary, output)
            return output
        } catch (failure: Exception) {
            temporary.delete()
            throw IOException("AES-GCM file decryption/authentication failed", failure)
        }
    }

    private fun keyStore(): KeyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }

    private fun temporarySibling(destination: File): File {
        val parent = destination.absoluteFile.parentFile
            ?: throw IOException("Destination has no parent directory")
        if (!parent.exists() && !parent.mkdirs()) throw IOException("Cannot create destination directory")
        return File.createTempFile(".sqrec-vault-", ".partial", parent)
    }

    private fun publish(temporary: File, destination: File) {
        val backup = if (destination.exists()) temporarySibling(destination) else null
        if (backup != null && !backup.delete()) throw IOException("Cannot prepare destination backup")
        if (backup != null && !destination.renameTo(backup)) {
            throw IOException("Cannot preserve existing destination")
        }
        if (!temporary.renameTo(destination)) {
            if (backup != null && !backup.renameTo(destination)) {
                throw IOException("Publish failed and destination rollback failed; backup=$backup")
            }
            throw IOException("Cannot publish completed file")
        }
        backup?.delete()
    }

    private fun readFully(input: FileInputStream, buffer: ByteArray) {
        var offset = 0
        while (offset < buffer.size) {
            val count = input.read(buffer, offset, buffer.size - offset)
            if (count < 0) throw IOException("Truncated encrypted file header")
            offset += count
        }
    }

    private companion object {
        const val DEFAULT_KEY_ALIAS = "com.alinor.sqrecorder.vault.file-aes-gcm.v1"
        const val ANDROID_KEYSTORE = "AndroidKeyStore"
        const val TRANSFORMATION = "AES/GCM/NoPadding"
        const val NONCE_BYTES = 12
        const val TAG_BITS = 128
        const val BUFFER_SIZE = 64 * 1024
        val MAGIC = byteArrayOf(0x53, 0x51, 0x56, 0x41, 0x55, 0x4c, 0x54, 0x31)
        const val HEADER_BYTES = 20
    }
}
