package com.alinor.sqrecorder.processing
import kotlin.math.abs
/** Stateful downward expander with smoothed floor; no synthetic speech or spectral claims. */
class NoiseReducer(private val attenuation:Float=0.12f,private val attack:Float=0.35f,private val release:Float=0.04f){init{require(attenuation in 0f..1f&&attack in 0f..1f&&release in 0f..1f)}
 private var floor=0.003f;private var gain=1f
 fun process(input:ShortArray):ShortArray{val out=ShortArray(input.size);for(i in input.indices){val amp=abs(input[i].toInt())/32768f;floor=floor*(1-release)+minOf(amp,floor*2)*release;val target=if(amp<floor*2)attenuation else 1f;gain+=(if(target<gain)attack else release)*(target-gain);out[i]=(input[i]*gain).toInt().coerceIn(-32768,32767).toShort()};return out}
 fun reset(){floor=0.003f;gain=1f}
}