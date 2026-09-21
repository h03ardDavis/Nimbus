package com.roxok.nimbus.ui.screen.trackScreen.data

import android.app.Application
import android.content.Context
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.data.AudioFileRepository
import com.roxok.nimbus.data.AudioFileRepositoryImpl
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.data.AudioPlayerState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MainTrackViewModel @Inject constructor(
    private val repository: AudioFileRepository
): ViewModel() {

    //val repository : AudioFileRepositoryImpl = AudioFileRepositoryImpl(application)

    var filterState by mutableStateOf(false)
        private set

    var sortState by mutableStateOf(false)
        private set

    var files by mutableStateOf(listOf<AudioFile>())
        private  set

    private var _player: MediaPlayer? = null

    private var _state by mutableStateOf(AudioPlayerState())
    val state: AudioPlayerState
        get() = _state


    init {
        loadMedias()
    }

    fun onEvent(event: AudioPlayerEvent){
        when(event){

            is AudioPlayerEvent.InitAudio -> initAudio(
                context = event.context,
                audio = event.audio,
                onAudioInitialized = event.onAudioInitialized,
            )
            is AudioPlayerEvent.Seek -> seek(position = event.position)
            is AudioPlayerEvent.LoadMedias -> loadMedias()
            is AudioPlayerEvent.Pause -> pause()
            is AudioPlayerEvent.Play -> play()
            is AudioPlayerEvent.Stop -> stop()



        }
    }

    private fun loadMedias() {
        viewModelScope.launch {
            _state = _state.copy(isLoading = true )
            repository.refreshTracks()
            repository.getTracksFromDb().collect { audios ->
                _state = _state.copy(
                    audios = prepareAudios(audios),
                    isLoading = false
                )
            }
        }
    }
    private fun prepareAudios(audioList: List<AudioFile>): List<AudioFile> {
        return audioList.map { audio ->
            val artist = if (audio.artist.contains("<unknown>")) {
                "Unknown artist"
            } else {
                audio.artist
            }
            audio.copy(artist = artist)
        }
    }

    private fun initAudio(audio: AudioFile, context: Context, onAudioInitialized: () -> Unit) {
        viewModelScope.launch {
            _state = _state.copy(isLoading = true)
            delay(800)

            val albumArt = repository.getAlbumArt(
                context = context,
                uri = audio.uri
            )

            val selectedAudio = audio.copy()
            selectedAudio.albumArt = albumArt
            _state = _state.copy(selectedAudio = selectedAudio)

            _player = MediaPlayer().apply {
                setDataSource(context, audio.uri)
                prepare()
            }
            _player?.setOnPreparedListener {
                onAudioInitialized()
            }

            _state =_state.copy(isLoading = false)

        }

    }

    private fun play() {
        _state = _state.copy(isPlaying = true)
        _player?.start()
    }

    private fun pause() {
        _state = _state.copy(isPlaying = false)

        _player?.pause()
    }

    private fun stop() {
        _player?.stop()
        _player?.reset()
        _player?.release()
        _state = _state.copy(isPlaying = false)
        _player = null
    }

    private fun seek(position: Float) {
        _player?.run { seekTo((position.toInt())) }
    }
}
