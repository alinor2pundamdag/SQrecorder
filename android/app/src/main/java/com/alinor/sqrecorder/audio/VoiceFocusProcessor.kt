package com.alinor.sqrecorder.audio

import kotlin.math.abs
import kotlin.math.max

/** Stateful lightweight voice-focus DSP: DC removal, noise gate and soft limiter. */
class VoiceFocusProcessor(private val gate: Float=0.012f, private val limit: Float=0.92f) {
 init { require(gate in 0f..0.2f); require(limit in 0.5f..1f) }
 private var dc=0.0
 fun process(input: ShortArray, output: ShortArray=input): ShortArray {
  require(output.size>=input.size)
  for(i in input.indices){ val x=input[i].toDouble()/32768.0; dc=0.995*dc+0.005*x; var y=x-dc
   if(abs(y)<gate)y=0.0
   y=(y/(1.0+abs(y))).let{it*2.0}; y=y.coerceIn(-limit.toDouble(),limit.toDouble())
   output[i]=(y*32767.0).toInt().toShort()
  };return output
 }
 fun reset(){dc=0.0}
}