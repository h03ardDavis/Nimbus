package com.roxok.nimbus.data

import android.graphics.Bitmap
import android.media.AudioMetadataMap
import android.net.Uri
import androidx.room.Entity

@Entity
data class AudioFile(
    val id: Long,
    val uri: Uri,
    val displayName: String,
    val artist: String,
    val duration: Int,
    val title: String,
    val albumId: Int?,
    val trackNumber: Int?,
    var albumArt: Bitmap?,
    val dateAdded: Long
){
    companion object {
        fun emptyMetadata(): AudioFile{
            return AudioFile(
                id = 0L,
                uri = Uri.EMPTY,
                displayName = "Unknown",
                artist = "Unknown",
                duration = 0,
                title = "Unknown",
                albumId = null,
                trackNumber = null,
                albumArt = null,
                dateAdded = 0L
            )
        }
    }
}