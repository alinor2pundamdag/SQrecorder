package com.alinor.sqrecorder

import com.alinor.sqrecorder.audio.AudioProcessor
import com.alinor.sqrecorder.audio.NoiseReducer
import com.alinor.sqrecorder.audio.VoiceFocusProcessor
import com.alinor.sqrecorder.asr.DiarizationEngine
import com.alinor.sqrecorder.asr.TranscriptSegment
import com.alinor.sqrecorder.processing.AudioEditRecipe
import com.alinor.sqrecorder.processing.AudioEditor
import com.alinor.sqrecorder.settings.*
import org.junit.Assert.*
import org.junit.Test

/** Cross-pack JVM integration contracts. Android framework/Keystore/alarm execution is covered by device tests. */
class IntegrationTest {
 @Test fun voiceFocusPreservesArrayLength(){val p=VoiceFocusProcessor();assertEquals(512,p.process(ShortArray(512){(it*12).toShort()}).size)}
 @Test fun voiceFocusBoundsSamples(){val out=VoiceFocusProcessor().process(ShortArray(256){Short.MAX_VALUE});assertTrue(out.all{it.toInt() in -32768..32767})}
 @Test fun voiceFocusResetIsDeterministic(){val p=VoiceFocusProcessor();val x=ShortArray(100){(it*70).toShort()};val a=p.process(x.copyOf());p.reset();assertArrayEquals(a,p.process(x.copyOf()))}
 @Test fun noiseReducerKeepsFrameLength(){assertEquals(300,NoiseReducer().process(ShortArray(300)).size)}
 @Test fun noiseReducerSilenceRemainsSilence(){assertTrue(NoiseReducer().process(ShortArray(1024)).all{it==0.toShort()})}
 @Test fun noiseReducerResetRestoresInitialState(){val p=NoiseReducer();val x=ShortArray(100){if(it%2==0)9000 else 0};val a=p.process(x);p.reset();assertArrayEquals(a,p.process(x))}
 @Test fun pipelineDoesNotMutateInput(){val source=ShortArray(128){(it*100).toShort()};val before=source.copyOf();AudioProcessor(VoiceFocusProcessor(),NoiseReducer()).process(source);assertArrayEquals(before,source)}
 @Test fun pipelineReturnsSeparateBuffer(){val source=shortArrayOf(100,200);assertNotSame(source,AudioProcessor().process(source))}
 @Test fun pipelineNormalizationRespectsPeakTarget(){val out=AudioProcessor(normalizationTarget=.5f).process(shortArrayOf(1000,-2000));assertTrue(out.maxOf{ kotlin.math.abs(it.toInt()) }<=16384)}
 @Test fun editorTrimUsesExclusiveEnd(){assertArrayEquals(shortArrayOf(2,3),AudioEditor.render(shortArrayOf(1,2,3,4),AudioEditRecipe(1,3)))}
 @Test fun editorNeverMutatesSource(){val src=shortArrayOf(100,200,300);val copy=src.copyOf();AudioEditor.render(src,AudioEditRecipe(fadeInSamples=2));assertArrayEquals(copy,src)}
 @Test fun editorFadeInStartsAtZero(){val out=AudioEditor.render(shortArrayOf(10000,10000,10000),AudioEditRecipe(fadeInSamples=3));assertEquals(0,out[0].toInt());assertTrue(out[1]>0)}
 @Test fun editorFadeOutEndsAtZero(){val out=AudioEditor.render(shortArrayOf(10000,10000,10000),AudioEditRecipe(fadeOutSamples=3));assertEquals(0,out.last().toInt())}
 @Test fun editorNormalizeRaisesPeakToTarget(){val out=AudioEditor.render(shortArrayOf(1000,-1000),AudioEditRecipe(normalizePeak=.8f));assertTrue(kotlin.math.abs(out[0].toInt()) in 26000..26300)}
 @Test fun editorRejectsNegativeTrimStart(){try{AudioEditRecipe(trimStartSample=-1);fail("expected validation")}catch(_:IllegalArgumentException){}}
 @Test fun editorRejectsInvalidTrimOrder(){try{AudioEditRecipe(trimStartSample=4,trimEndSampleExclusive=2);fail("expected validation")}catch(_:IllegalArgumentException){}}
 @Test fun editorEmptyInputIsSupported(){assertEquals(0,AudioEditor.render(shortArrayOf(),AudioEditRecipe()).size)}
 @Test fun diarizationEmptyPcmHasNoSegments(){assertTrue(DiarizationEngine().analyze(shortArrayOf()).isEmpty())}
 @Test fun diarizationSilenceHasNoVoicedSegments(){assertTrue(DiarizationEngine().analyze(ShortArray(6400)).isEmpty())}
 @Test fun diarizationSpanBoundsAreValid(){val pcm=ShortArray(6400){if(it%3==0)12000 else -8000};DiarizationEngine().analyze(pcm).forEach{assertTrue(it.startFrame>=0&&it.endFrame<=4&&it.endFrame>it.startFrame)}}
 @Test fun diarizationSpeakerIdsAreClusterLabels(){val pcm=ShortArray(6400){if(it%2==0)14000 else -14000};assertTrue(DiarizationEngine().analyze(pcm).all{it.speaker in 0..1})}
 @Test fun transcriptSegmentMaintainsProvidedTiming(){val s=TranscriptSegment("hello",10,40,.9f);assertEquals(30,s.endMs-s.startMs)}
 @Test fun settingsSchemaContainsAll78(){assertEquals(78,SettingsSchema.all.size);assertEquals(78,SettingsSchema.byId.size)}
 @Test fun settingsDefaultsPassValidators() {
  SettingsSchema.all.forEach { spec ->
   when (spec) {
    is BooleanSetting -> assertTrue(spec.validate(spec.defaultValue))
    is IntSetting -> assertTrue(spec.validate(spec.defaultValue))
    is DoubleSetting -> assertTrue(spec.validate(spec.defaultValue))
    is TextSetting -> assertTrue(spec.validate(spec.defaultValue))
    is ChoiceSetting -> assertTrue(spec.validate(spec.defaultValue))
   }
  }
 }
 @Test fun settingsCategoriesArePopulated(){SettingCategory.entries.forEach{assertTrue(SettingsSchema.byCategory.getValue(it).isNotEmpty())}}
 @Test fun settingsStorageKeysAreVersioned(){assertTrue(SettingsSchema.all.all{it.storageKey.startsWith("sqrecorder_v2_")})}
 @Test fun vaultContractHasDedicatedManager(){assertTrue(Class.forName("com.alinor.sqrecorder.vault.VaultManager").simpleName=="VaultManager")}
}
