package com.roxok.nimbus.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class AudioFileRepository(context: Context) {

    private val mediaReader = MediaReader(context)


    suspend fun fetchAudioFile() : Flow<List<AudioFile>>{
        return mediaReader.getAllAudioData()
    }
}