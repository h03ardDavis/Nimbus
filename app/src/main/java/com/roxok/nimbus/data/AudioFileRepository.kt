package com.roxok.nimbus.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

interface AudioFileRepository {


    suspend fun fetchAudioFile() : Flow<List<AudioFile>>


    suspend fun getAlbumArt(context: Context, uri: Uri) : Bitmap?
}