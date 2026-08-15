package com.roxok.nimbus.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import com.roxok.nimbus.data.MediaReader

class AudioFileRepositoryImpl(
    private val context: Context,
    private val mediaReader: MediaReader = MediaReader(context)
): AudioFileRepository {

    override suspend fun fetchAudioFile(): Flow<List<AudioFile>>{
        return withContext(Dispatchers.IO){
            mediaReader.getAllAudioData()
        }
    }

    override suspend fun getAlbumArt(context: Context, uri: Uri) : Bitmap?{
        return withContext(Dispatchers.IO){
            mediaReader.getAlbumArt(
                context = context,
                uri = uri
            )
        }
    }
}
