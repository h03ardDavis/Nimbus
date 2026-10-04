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

    private suspend fun getCachedAlbumArtPath(albumId: Int, uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val cacheDir = File(context.cacheDir, "album_art")
            if (!cacheDir.exists() && !cacheDir.mkdirs()) {
                return@withContext null
            }

            val artFile = File(cacheDir, "album_$albumId.jpg")
            if (artFile.exists()) return@withContext artFile.absolutePath

            val bitmap = mediaReader.getAlbumArt(context, uri) ?: return@withContext null

            val tempFile = File(cacheDir, "album_${albumId}_tmp.jpg")
            tempFile.outputStream().use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, out)
            }

            if (tempFile.renameTo(artFile)) {
                artFile.absolutePath
            } else {
                tempFile.delete()
                null
            }
        } catch (e: Exception) {
            // e.printStackTrace() or Log.e("AlbumArtCache", "Failed to cache art", e)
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
