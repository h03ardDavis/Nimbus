package com.roxok.nimbus.ui.screen.libraryScreen

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.data.AudioFileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LibraryViewModel (
    application: Application
): AndroidViewModel(application) {
    val audioFileRepository : AudioFileRepository // = AudioFileRepository(application)
        get() {
            TODO()
        }

    var files by mutableStateOf<List<AudioFile>>(emptyList())
        private set

    var recentAddedFiles by mutableStateOf<List<AudioFile>>(emptyList())
        private set

    fun loadData(){
        viewModelScope.launch {
            audioFileRepository.fetchAudioFile()
                .map { audioFiles ->
                    val recent = audioFiles
                        .sortedByDescending { it.dateAdded }

                    Pair(audioFiles, recent)
                }
                .collect { (originalList, recentList) ->
                    files = originalList
                    recentAddedFiles = recentList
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