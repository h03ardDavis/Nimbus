package com.roxok.nimbus.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import kotlinx.coroutines.flow.Flow
interface AudioFileRepository {

    fun getTracksFromDb(): Flow<List<AudioFile>>

    suspend fun refreshTracks()

    suspend fun getAlbumArt(context: Context, uri: Uri) : Bitmap?
}