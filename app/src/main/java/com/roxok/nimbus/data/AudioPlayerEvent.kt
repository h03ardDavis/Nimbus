package com.roxok.nimbus.data

import android.content.Context

sealed class AudioPlayerEvent {
    data class InitAudio(
        val audio: AudioFile,
        val context: Context,
        val onAudioInitialized: () -> Unit
    ): AudioPlayerEvent()

    data class Seek(val position: Float): AudioPlayerEvent()

    object Play: AudioPlayerEvent()
    object Pause: AudioPlayerEvent()
    object Stop: AudioPlayerEvent()
    object LoadMedias: AudioPlayerEvent()

}