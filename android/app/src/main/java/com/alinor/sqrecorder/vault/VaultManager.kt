package com.alinor.sqrecorder.vault
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.io.*
import java.security.KeyStore
import javax.crypto.*
import javax.crypto.spec.GCMParameterSpec
/** AES-256-GCM file protection; output is published only after authenticated close. */
class VaultManager(private val alias:String="sqrecorder.vault.aes"){
 private fun key():SecretKey{val store=KeyStore.getInstance("AndroidKeyStore").apply{load(null)};(store.getKey(alias,null) as? SecretKey)?.let{return it};val generator=KeyGenerator.getInstance("AES","AndroidKeyStore");generator.init(KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).setKeySize(256).build());return generator.generateKey()}
 fun encrypt(source:File,destination:File){require(source.isFile&&!destination.exists());val nonce=ByteArray(12).also(java.security.SecureRandom()::nextBytes);val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.ENCRYPT_MODE,key(),GCMParameterSpec(128,nonce));val temp=File(destination.parentFile,destination.name+".pending");try{FileOutputStream(temp).use{it.write(MAGIC);it.write(nonce);CipherOutputStream(it,cipher).use{out->source.inputStream().use{it.copyTo(out)}}};check(temp.renameTo(destination)){"Atomic vault publication failed"}}catch(t:Throwable){temp.delete();throw t}}
 fun decrypt(source:File,destination:File){require(source.isFile&&!destination.exists());val temp=File(destination.parentFile,destination.name+".pending");try{DataInputStream(FileInputStream(source)).use{input->val header=ByteArray(16);input.readFully(header);require(header.copyOfRange(0,4).contentEquals(MAGIC)){"Invalid vault format"};val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,key(),GCMParameterSpec(128,header.copyOfRange(4,16)));CipherInputStream(input,cipher).use{plain->FileOutputStream(temp).use{plain.copyTo(it)}}};check(temp.renameTo(destination)){"Atomic vault publication failed"}}catch(t:Throwable){temp.delete();throw t}}
 companion object{private val MAGIC=byteArrayOf(0x53,0x51,0x56,0x31)}
}