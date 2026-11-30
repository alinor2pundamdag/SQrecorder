package com.alinor.sqrecorder.vault

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.FilterOutputStream
import java.security.KeyStore
import java.security.SecureRandom
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import javax.crypto.Cipher
import javax.crypto.CipherInputStream
import javax.crypto.CipherOutputStream
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/** App-private AES-256-GCM vault; authenticated decryption publishes only after tag verification. */
class VaultManager(private val alias:String="sqrecorder.vault.aes") {
 private fun key():SecretKey {
  val ks=KeyStore.getInstance("AndroidKeyStore").apply{load(null)}
  (ks.getKey(alias,null) as? SecretKey)?.let{return it}
  val generator=KeyGenerator.getInstance("AES","AndroidKeyStore")
  generator.init(KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
   .setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).setKeySize(256).build())
  return generator.generateKey()
 }
 fun encrypt(source:File,destination:File) {
  require(source.isFile&&!destination.exists());require(destination.parentFile?.isDirectory==true)
  val nonce=ByteArray(12).also(SecureRandom()::nextBytes);val cipher=Cipher.getInstance("AES/GCM/NoPadding")
  cipher.init(Cipher.ENCRYPT_MODE,key(),GCMParameterSpec(128,nonce));val temp=tempFor(destination)
  try {
   FileOutputStream(temp).use{file->file.write(MAGIC);file.write(nonce);CipherOutputStream(object:FilterOutputStream(file){override fun close(){flush()}},cipher).use{out->FileInputStream(source).use{it.copyTo(out)}};file.fd.sync()}
   publish(temp,destination)
  }catch(t:Throwable){temp.delete();throw t}
 }
 fun decrypt(source:File,destination:File) {
  require(source.isFile&&!destination.exists());require(destination.parentFile?.isDirectory==true)
  val temp=tempFor(destination)
  try {
   FileInputStream(source).use{raw->val header=ByteArray(16);val read=raw.read(header);require(read==header.size&&header.copyOfRange(0,4).contentEquals(MAGIC)){"Invalid SQV vault header"}
    val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,key(),GCMParameterSpec(128,header.copyOfRange(4,16)))
    CipherInputStream(raw,cipher).use{plain->FileOutputStream(temp).use{out->plain.copyTo(out);out.fd.sync()}}
   }
   publish(temp,destination)
  }catch(t:Throwable){temp.delete();throw t}
 }
 private fun tempFor(destination:File)=File.createTempFile(destination.name+".",".pending",destination.parentFile)
 private fun publish(temp:File,destination:File){
  try{Files.move(temp.toPath(),destination.toPath(),StandardCopyOption.ATOMIC_MOVE)}
  catch(_:java.nio.file.AtomicMoveNotSupportedException){check(temp.renameTo(destination)){"Vault publication failed"}}
  check(destination.isFile&&destination.length()>0){"Vault output not published"}
 }
 companion object{private val MAGIC=byteArrayOf(0x53,0x51,0x56,0x31)}
}
