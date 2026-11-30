package com.alinor.sqrecorder.processing
import kotlin.math.abs
import kotlin.math.roundToInt
data class AudioEditRecipe(val trimStartSample:Int=0,val trimEndSampleExclusive:Int?=null,val fadeInSamples:Int=0,val fadeOutSamples:Int=0,val normalizePeak:Float?=null){
 init{require(trimStartSample>=0&&(trimEndSampleExclusive==null||trimEndSampleExclusive>=trimStartSample));require(fadeInSamples>=0&&fadeOutSamples>=0);normalizePeak?.let{require(it in .05f..1f)}}
}
/** Edits render to a new PCM buffer; source bytes are never modified. */
object AudioEditor{
 fun render(source:ShortArray,recipe:AudioEditRecipe):ShortArray{
  val end=(recipe.trimEndSampleExclusive?:source.size).coerceAtMost(source.size);require(recipe.trimStartSample<=end&&recipe.trimStartSample<=source.size)
  val out=source.copyOfRange(recipe.trimStartSample,end);val fi=recipe.fadeInSamples.coerceAtMost(out.size);val fo=recipe.fadeOutSamples.coerceAtMost(out.size)
  for(i in out.indices){var g=1.0;if(fi>0&&i<fi)g*=i.toDouble()/fi;val remain=out.lastIndex-i;if(fo>0&&remain<fo)g*=remain.toDouble()/fo;out[i]=(out[i]*g).roundToInt().coerceIn(-32768,32767).toShort()}
  recipe.normalizePeak?.let{target->val peak=out.maxOfOrNull{abs(it.toInt())}?:0;if(peak>0){val scale=target*32767.0/peak;out.indices.forEach{i->out[i]=(out[i]*scale).roundToInt().coerceIn(-32768,32767).toShort()}}};return out
 }
}