package com.roxok.nimbus.data

import android.content.Context
import com.roxok.nimbus.ui.screen.trackScreen.data.AudioFile
import com.roxok.nimbus.ui.screen.trackScreen.data.MediaReader
import kotlinx.coroutines.flow.Flow

class AudioFileRepository(context: Context) {

    private val mediaReader = MediaReader(context)


    suspend fun fetchAudioFile() : Flow<List<AudioFile>>{
        return mediaReader.getAllAudioData()
    }
}