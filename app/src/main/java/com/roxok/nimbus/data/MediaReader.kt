package com.roxok.nimbus.data

import android.Manifest
import android.content.ContentUris
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.compose.ui.res.painterResource
import androidx.core.content.ContextCompat
import com.roxok.nimbus.R
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import dagger.hilt.android.qualifiers.ApplicationContext

class MediaReader @Inject constructor(
    @ApplicationContext var context: Context
) {
    suspend fun getAllAudioData(): Flow<List<AudioFile>> = flow {
        // Not having permission on < 33 makes the app crash
        // when attempting to query
        val skipQuery = if (Build.VERSION.SDK_INT <= 32) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
        } else false

        if (skipQuery) {
            emit(emptyList())
            return@flow
        }

        val mediaFiles = mutableListOf<AudioFile>()
        val queryUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI

        val projection: Array<String> = arrayOf(
            MediaStore.Audio.AudioColumns._ID,
            MediaStore.Audio.AudioColumns.DISPLAY_NAME,
            MediaStore.Audio.AudioColumns.ARTIST,
            MediaStore.Audio.AudioColumns.DURATION,
            MediaStore.Audio.AudioColumns.TITLE,
            MediaStore.Audio.AudioColumns.ALBUM_ID,
            MediaStore.Audio.AudioColumns.TRACK,
            MediaStore.Audio.AudioColumns.DATE_ADDED
        )
        val selection = "${MediaStore.Audio.Media.IS_MUSIC} != 0"
        val sortOrder = "${MediaStore.Audio.AudioColumns.DISPLAY_NAME} ASC"

        context.contentResolver.query(
            queryUri,
            projection,
            selection,
            null,
            sortOrder
        )?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(projection.first())
            val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.DISPLAY_NAME)
            val artistColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.ARTIST)
            val durationColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.DURATION)
            val titleColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.TITLE)
            val albumIdColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.ALBUM_ID)
            val trackColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.TRACK)
            val dateAddedColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.AudioColumns.DATE_ADDED)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val contentUri =
                    ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id)

                mediaFiles += AudioFile(
                    id = id,
                    uri = contentUri,
                    displayName = cursor.getString(nameColumn),
                    artist = cursor.getString(artistColumn),
                    duration = cursor.getInt(durationColumn),
                    title = cursor.getString(titleColumn),
                    albumId = cursor.getInt(albumIdColumn),
                    trackNumber = cursor.getInt(trackColumn),
                    albumArt = getAlbumArt(context, contentUri),
                    dateAdded = cursor.getLong(dateAddedColumn)
                )
            }
        }
        emit(mediaFiles)
    }

    suspend fun getAlbumArt(context: Context, uri: Uri) : Bitmap? = withContext(
        Dispatchers.IO
    ) {
        val mmr = MediaMetadataRetriever()
        mmr.setDataSource(context, uri)
        val bitmap: Bitmap? = try{
            val data = mmr.embeddedPicture
            if(data != null){
                BitmapFactory.decodeByteArray(data, 0, data.size)
            }else{
                BitmapFactory.decodeResource(context.resources, R.drawable.album_cover_placeholder)
            }
        }catch(exp: Exception){
            null
        }finally {
            mmr.release()
        }
        return@withContext bitmap
    }
}