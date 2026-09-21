package com.roxok.nimbus.data

import android.graphics.Bitmap
import android.media.AudioMetadataMap
import android.net.Uri
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "metadata_table")
data class AudioFile(
    @PrimaryKey val id: Long,
    val uri: Uri,
    val displayName: String,
    val artist: String,
    val duration: Int,
    val title: String,
    val albumId: Int?,
    val trackNumber: Int?,
    val albumArtPath: String?,
    val dateAdded: Long
){
    @Ignore
    var albumArt: Bitmap? = null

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
                albumArtPath = null,
                dateAdded = 0L
            )
        }
    }
}