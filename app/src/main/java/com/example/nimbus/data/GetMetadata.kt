package com.example.nimbus.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaMetadataRetriever
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class TrackMetaData(
    val title: String?,
    val artist: String?,
    val album: String?,
    val artworkBytes: ByteArray?
)

suspend fun getMetadata(context: Context, uri: Uri?): TrackMetaData = withContext(Dispatchers.IO){
    if (uri == null) return@withContext TrackMetaData(null, null, null, null)
    val mmr = MediaMetadataRetriever()
    try {
        mmr.setDataSource(context, uri)

        val title = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_TITLE)
        val artist = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ARTIST)
        val album = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ALBUM)

        val artBytes = mmr.embeddedPicture

        TrackMetaData(title, artist, album, artBytes)
    } catch (e: Exception) {
        e.printStackTrace()
        TrackMetaData(null, null, null, null)
    } finally {
        try {
            mmr.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}