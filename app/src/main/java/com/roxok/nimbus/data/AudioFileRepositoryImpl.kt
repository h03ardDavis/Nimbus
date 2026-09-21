package com.roxok.nimbus.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import com.roxok.nimbus.data.MediaReader
import java.io.File
import java.io.FileOutputStream

class AudioFileRepositoryImpl(
    private val context: Context,
    private val mediaReader: MediaReader,
    private val audioDao: AudioDao
): AudioFileRepository {

    override fun getTracksFromDb(): Flow<List<AudioFile>> {
        return audioDao.getAll()
    }

    override suspend fun refreshTracks() {
        withContext(Dispatchers.IO) {
            val tracks = mediaReader.getAllAudioData().first()
            if (tracks.isNotEmpty()) {
                val updatedTracks = tracks.map { track ->
                    val albumArtPath = if (track.albumId != null) {
                        getCachedAlbumArtPath(track.albumId, track.uri)
                    } else null
                    track.copy(albumArtPath = albumArtPath)
                }
                audioDao.clearTracks()
                audioDao.insertAll(updatedTracks)
            }
        }
    }

    private suspend fun getCachedAlbumArtPath(albumId: Int, uri: Uri): String? {
        val cacheDir = File(context.cacheDir, "album_art")
        if (!cacheDir.exists()) cacheDir.mkdirs()

        val artFile = File(cacheDir, "album_$albumId.png")
        if (artFile.exists()) return artFile.absolutePath

        val bitmap = mediaReader.getAlbumArt(context, uri) ?: return null
        return try {
            FileOutputStream(artFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            artFile.absolutePath
        } catch (e: Exception) {
            null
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
