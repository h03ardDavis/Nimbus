package com.roxok.nimbus.ui.screen.playerScreen.data

import android.content.Context
import android.media.MediaPlayer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.data.AudioFileRepository
import jakarta.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext


class PlayerViewModel @Inject constructor(
    private val repository: AudioFileRepository

): ViewModel() {
    private var _player: MediaPlayer? = null

    init {
        loadMedias()
    }

    fun onEvent(event: AudioPlayerEvent){
        when(event){
            is AudioPlayerEvent.InitAudio -> initAudio(
                context = event.context,
                audio = event.audio
            )

            is AudioPlayerEvent.Seek -> seek(position = event.position)
            is AudioPlayerEvent.LoadMedias -> loadMedias()
            is AudioPlayerEvent.Pause -> pause()
            is AudioPlayerEvent.Play -> play()
            is AudioPlayerEvent.Stop -> stop()



        }
    }
    private val _state = MutableStateFlow(AudioPlayerState())
    val state = _state.asStateFlow()


    private fun loadMedias() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val audios = withContext(Dispatchers.IO) {
                prepareAudios()
            }
            _state.update {
                it.copy(
                    audios = audios,
                    isLoading = false
                )
            }
        }
    }
    private suspend fun prepareAudios(): List<AudioFile> {
        val audioList = repository.fetchAudioFile().first()
        return audioList.map { audio ->
            val artist = if (audio.artist.contains("<unknown>")) {
                "Unknown artist"
            } else {
                audio.artist
            }
            audio.copy(artist = artist)
        }
    }

    private fun initAudio(audio: AudioFile, context: Context) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(800)

            val albumArt = repository.getAlbumArt(
                context = context,
                uri = audio.uri
            )
            _state.update { it.copy(selectedAudio = audio.copy(albumArt = albumArt)) }
            _player = MediaPlayer().apply {
                setDataSource(context, audio.uri)
                prepare()
            }
            _state.update { it.copy(isLoading = true) }

        }

    }

    private fun play() {
        _state.update { it.copy(isLoading = true) }
        _player?.start()
    }

    private fun pause() {
        _state.update { it.copy(isLoading = false) }
        _player?.pause()
    }

    private fun stop() {
        _player?.stop()
        _player?.reset()
        _player?.release()
        _state.update { it.copy(isPlaying = false) }
        _player = null
    }

    private fun seek(position: Float) {
        _player?.seekTo((position.toInt()))
    }
}