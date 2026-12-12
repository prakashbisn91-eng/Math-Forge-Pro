package com.isimathforge.app.utils

import android.media.AudioManager
import android.media.ToneGenerator

object SoundHelper {
    private var toneGen: ToneGenerator? = null

    private fun getTone(): ToneGenerator? {
        return try {
            if (toneGen == null) {
                toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
            }
            toneGen
        } catch (_: Exception) {
            null
        }
    }

    fun playCorrect(enabled: Boolean) {
        if (!enabled) return
        try { getTone()?.startTone(ToneGenerator.TONE_PROP_ACK, 90) } catch (_: Exception) {}
    }

    fun playWrong(enabled: Boolean) {
        if (!enabled) return
        try { getTone()?.startTone(ToneGenerator.TONE_PROP_NACK, 130) } catch (_: Exception) {}
    }

    fun playCombo(enabled: Boolean) {
        if (!enabled) return
        try { getTone()?.startTone(ToneGenerator.TONE_PROP_BEEP2, 120) } catch (_: Exception) {}
    }
}
