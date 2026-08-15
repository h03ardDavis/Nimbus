package com.roxok.nimbus.data

data class AudioPlayerState (
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false,
    val audios: List<AudioFile> = emptyList(),
    val selectedAudio: AudioFile = AudioFile.emptyMetadata()
){
}