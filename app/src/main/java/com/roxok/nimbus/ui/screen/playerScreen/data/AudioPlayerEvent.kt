package com.roxok.nimbus.ui.screen.playerScreen.data

import android.content.Context
import com.roxok.nimbus.data.AudioFile

sealed class AudioPlayerEvent {
    data class InitAudio(
        val audio: AudioFile,
        val context: Context,
        val onAudioInitialized: () -> Unit
    ): AudioPlayerEvent()

    data class Seek( val position: Float): AudioPlayerEvent()

    object Play: AudioPlayerEvent()
    object Pause: AudioPlayerEvent()
    object Stop: AudioPlayerEvent()
    object LoadMedias: AudioPlayerEvent()

}