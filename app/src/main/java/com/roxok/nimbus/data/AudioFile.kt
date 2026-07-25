package com.roxok.nimbus.data

import android.net.Uri

data class AudioFile(
    val id: Long,
    val uri: Uri,
    val displayName: String,
    val artist: String?,
    val duration: Int,
    val title: String?,
    val albumId: Int?,
    val trackNumber: Int?,
    var albumArt: ByteArray?,
    val dateAdded: Long
)