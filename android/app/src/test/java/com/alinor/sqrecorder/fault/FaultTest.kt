package com.alinor.sqrecorder.fault

import com.alinor.sqrecorder.capture.CaptureSessionJournal
import org.junit.Assert.*
import org.junit.Test
import java.io.File
import java.util.UUID

/** Fault-focused tests against the production SQJ writer/scanner. */
class FaultTest {
 @Test fun forceStopLeavesRecoverableNonTerminalJournal() {
  val dir=createTempDir(prefix="sqrec-force-stop")
  val journal=File(dir,"force-stop.sqj")
  CaptureSessionJournal.create(journal,UUID.randomUUID()).use {
   it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,1)
   it.append(CaptureSessionJournal.RECORD_CAPTURE_STARTED,2)
   it.append(CaptureSessionJournal.RECORD_CAPTURE_STOP_REQUESTED,3)
   // Simulate process termination: writer closes without terminal/finalized record.
  }
  val scan=CaptureSessionJournal.scan(journal)
  assertTrue(scan.valid);assertFalse(scan.finalized);assertEquals(3L,scan.lastSequence)
  dir.deleteRecursively()
 }
 @Test fun interruptedAppendTailIsRejectedAndPreservedForRecovery() {
  val dir=createTempDir(prefix="sqrec-crash-tail")
  val journal=File(dir,"torn.sqj")
  CaptureSessionJournal.create(journal,UUID.randomUUID()).use { it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,10) }
  val original=journal.readBytes()
  journal.appendBytes(byteArrayOf(0x04,0x00,0x00))
  val damaged=journal.readBytes()
  val scan=CaptureSessionJournal.scan(journal)
  assertFalse(scan.valid);assertTrue(scan.damagedTail)
  assertArrayEquals(damaged,journal.readBytes())
  assertTrue(journal.length()>original.size)
  dir.deleteRecursively()
 }
 @Test fun storageFailureEvidenceIsNeverAutoPromotedOrTruncated() {
  val dir=createTempDir(prefix="sqrec-enospc")
  val journal=File(dir,"low-space.sqj")
  CaptureSessionJournal.create(journal,UUID.randomUUID()).use { it.append(CaptureSessionJournal.RECORD_SESSION_CREATED,1) }
  // Deterministic ENOSPC stand-in: truncate a record at the write boundary.
  // The production scanner must fail closed exactly as it does after a partial disk write.
  val committed=journal.readBytes()
  journal.appendBytes(byteArrayOf(0x70,0x00,0x00,0x00,0x53,0x51))
  val afterFault=journal.readBytes()
  val scan=CaptureSessionJournal.scan(journal)
  assertFalse(scan.valid);assertTrue(scan.damagedTail);assertArrayEquals(afterFault,journal.readBytes())
  assertTrue(journal.length()>committed.size)
  dir.deleteRecursively()
 }
}
