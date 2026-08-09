package com.roxok.nimbus.ui.screen.playerScreen.data

import com.roxok.nimbus.data.AudioFile

data class AudioPlayerState (
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false,
    val audios: List<AudioFile> = emptyList(),
    val selectedAudio: AudioFile = AudioFile.emptyMetadata()
){
}