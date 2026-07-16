package com.roxok.nimbus.ui.screen.trackScreen.data

import android.app.Application
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.roxok.nimbus.data.AudioFileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainTrackViewModel(
    application: Application
): AndroidViewModel(application) {

    val audioFileRepository : AudioFileRepository = AudioFileRepository(application)

    var filterState by mutableStateOf(false)
        private set

    var sortState by mutableStateOf(false)
        private set

    var files by mutableStateOf(listOf<AudioFile>())
        private  set

    fun loadData(){
        viewModelScope.launch {
            audioFileRepository.fetchAudioFile().collect { audioFiles ->
                files = audioFiles
            }
        }
    }
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading
        .onStart { loadData() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            false
        )



}
