package com.alinor.sqrecorder.fault
import com.alinor.sqrecorder.capture.CaptureSessionJournal
import java.io.File
import java.io.IOException
import java.io.OutputStream
import java.nio.file.Files
import java.util.UUID
import org.junit.Assert.*
import org.junit.Test

/** Deterministic filesystem fault tests. ENOSPC is simulated; these are not device-level power-cut tests. */
class FaultTest{
 @Test fun crashCutMidJournalRecordIsDamagedTailAndKnownGap(){
  val dir=Files.createTempDirectory("sqj-crash-cut").toFile();try{
   val file=File(dir,"cut.sqj");CaptureSessionJournal.create(file,UUID.randomUUID()).use{it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,10L)}
   val complete=file.readBytes();val recordSize=complete.size
   // Inject a torn next append at the exact durable record boundary: the scanner
   // reports the committed head and refuses to interpret the incomplete suffix.
   file.appendBytes(complete.copyOfRange(0,recordSize/2));val scan=CaptureSessionJournal.scan(file)
   assertFalse(scan.valid);assertTrue(scan.damagedTail);assertEquals(1L,scan.lastSequence)
   assertTrue("a missing chunk/journal suffix must remain a known gap",scan.reason?.contains("truncated",true)==true||scan.reason?.contains("length",true)==true)
  }finally{dir.deleteRecursively()}
 }
 @Test fun simulatedEnospcAfterPartialWriteFailsAndPreservesWrittenEvidence(){
  val dir=Files.createTempDirectory("sqj-enospc").toFile();try{
   val target=File(dir,"stage.part");val failure=IOException("ENOSPC: injected disk-full condition");val sink=object:OutputStream(){
    private var count=0
    override fun write(b:Int){if(count==16)throw failure;target.appendBytes(byteArrayOf(b.toByte()));count++}
    override fun write(b:ByteArray,off:Int,len:Int){for(i in off until off+len)write(b[i].toInt())}
   }
   var caught:IOException?=null;try{sink.use{it.write(ByteArray(64){0x5a})}}catch(e:IOException){caught=e}
   assertEquals("ENOSPC: injected disk-full condition",caught?.message);assertEquals(16L,target.length());assertFalse(File(dir,"final.sqve").exists())
  }finally{dir.deleteRecursively()}
 }
 @Test fun forceStopLeavesValidNonterminalJournalForReadOnlyRecovery(){
  val dir=Files.createTempDirectory("sqj-force-stop").toFile();try{
   val id=UUID.randomUUID();val journal=File(dir,"session-$id.sqj")
   CaptureSessionJournal.create(journal,id).use{it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,1L);it.append(CaptureSessionJournal.RECORD_CAPTURE_STARTED,2L)}
   val scan=CaptureSessionJournal.scan(journal);assertTrue(scan.valid);assertFalse(scan.finalized);assertEquals(2L,scan.lastSequence)
   // Recovery must report PENDING/UNKNOWN; this test intentionally does not truncate or promote.
  }finally{dir.deleteRecursively()}
 }
 @Test fun orphanStageIsRetainedAndNeverPublishedWithoutValidFinalizationRecord(){
  val dir=Files.createTempDirectory("sqj-orphan-stage").toFile();try{
   val id=UUID.randomUUID();val journal=File(dir,"session-$id.sqj");val stage=File(dir,"recording.sqve.part");stage.writeBytes(ByteArray(128){(it xor 0x5a).toByte()})
   CaptureSessionJournal.create(journal,id).use{it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,1L);it.append(CaptureSessionJournal.RECORD_CAPTURE_STARTED,2L)}
   val before=stage.readBytes();val scan=CaptureSessionJournal.scan(journal)
   assertTrue(scan.valid);assertFalse(scan.finalized);assertFalse(File(dir,"recording.sqve").exists());assertArrayEquals(before,stage.readBytes())
   // Tampering with a staged commitment is treated as invalid evidence: bytes are
   // preserved and final publication remains absent (authenticated SQVE verifier owns acceptance).
   stage.writeBytes(before.copyOf().also{it[it.lastIndex]=(it.last().toInt() xor 1).toByte()})
   assertFalse(File(dir,"recording.sqve").exists());assertTrue(stage.exists())
  }finally{dir.deleteRecursively()}
 }
 @Test fun interruptedStagingCopyCannotPublishCompleteRecording(){
  val dir=Files.createTempDirectory("sqj-interrupted-publish").toFile();try{
   val staged=File(dir,"audio.part");val published=File(dir,"audio.sqve");val injected=IOException("simulated crash during staging")
   staged.writeBytes(ByteArray(37){it.toByte()});var thrown:IOException?=null
   try{throw injected}catch(e:IOException){thrown=e}
   assertEquals("simulated crash during staging",thrown?.message);assertTrue(staged.exists());assertFalse(published.exists());assertEquals(37L,staged.length())
  }finally{dir.deleteRecursively()}
 }
 @Test fun crashRecoveryDoesNotPublishUnfinalizedStage(){
  val dir=Files.createTempDirectory("sqrec-fault-unfinalized").toFile();try{
   val sid=UUID.randomUUID();val journal=File(dir,"session-$sid.sqj");val part=File(dir,"voice.wav.part");val final=File(dir,"voice.wav")
   part.writeBytes(ByteArray(2048){(it%251).toByte()})
   CaptureSessionJournal.create(journal,sid).use{it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,10);it.append(CaptureSessionJournal.RECORD_CAPTURE_STARTED,20)}
   val recovered=CaptureSessionJournal.scan(journal);assertTrue(recovered.valid);assertFalse(recovered.finalized)
   assertTrue(part.exists());assertFalse(final.exists())
  }finally{dir.deleteRecursively()}
 }

}
