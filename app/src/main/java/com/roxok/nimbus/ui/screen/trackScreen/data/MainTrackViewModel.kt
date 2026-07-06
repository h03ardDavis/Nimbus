package com.roxok.nimbus.ui.screen.trackScreen.data

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.roxok.nimbus.media.AudioFile
import com.roxok.nimbus.media.MediaReader
import kotlinx.coroutines.launch

class MainTrackViewModel(
    application: Application
): AndroidViewModel(application) {

    private val mediaReader = MediaReader(application)

    var filterState by mutableStateOf(false)
        private set

    var sortState by mutableStateOf(false)
        private set


    var files by mutableStateOf(listOf<AudioFile>())
        private set

    init {
        viewModelScope.launch {
            mediaReader.getAllAudioData().collect { audioList ->
                files = audioList
            }
        }
    }
}
