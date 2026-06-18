package com.example.nimbus.utils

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
    val artwork: Bitmap?
)

suspend fun getMetadata(context: Context, uri: Uri?): TrackMetaData = withContext(Dispatchers.IO){
    val mmr = MediaMetadataRetriever()
    try {
        mmr.setDataSource(context,uri)

        val title = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_TITLE)
        val artist = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ARTIST)
        val album = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ALBUM)

        val artBytes = mmr.embeddedPicture
        val artwork = if (artBytes != null) {
            BitmapFactory.decodeByteArray(artBytes,0,artBytes.size)
        }else null

        TrackMetaData(title,artist,album, artwork)
    } finally {
        mmr.release()
    }
}