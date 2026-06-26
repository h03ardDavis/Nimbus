package com.roxok.nimbus.ui.screen.trackScreen.data
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainTrackViewModel: ViewModel() {

    var filterState by mutableStateOf(false)
        private set

    var sortState by mutableStateOf(false)
        private set

}