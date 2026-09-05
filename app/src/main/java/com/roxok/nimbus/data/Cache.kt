package com.roxok.nimbus.data

import android.graphics.Bitmap
import android.net.Uri
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow


@Entity("tracks")
data class AudioEntity(
    @PrimaryKey val id: Long,
    @ColumnInfo(name = "uri") val uri: Uri,
    @ColumnInfo(name = "displayName") val displayName: String,
    @ColumnInfo(name = "artist") val artist: String,
    @ColumnInfo(name = "duration") val duration: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "albumId") val albumId: Int?,
    @ColumnInfo(name = "trackNumber") val trackNumber: Int?,
    @ColumnInfo(name = "albumArt") var albumArt: Bitmap?,
    @ColumnInfo(name = "dateAdded") val dateAdded: Long
){
    companion object {
        fun emptyMetadata(): AudioFile{
            return AudioFile(
                id = 0L,
                uri = Uri.EMPTY,
                displayName = "",
                artist = "",
                duration = 0,
                title = "",
                albumId = null,
                trackNumber = null,
                albumArt = null,
                dateAdded = 0L
            )
        }
    }
}

@Dao
interface AudioDao {
    @Query("SELECT * FROM tracks")
    fun getTracks(): Flow<List<AudioFile>>

    @Query("DELETE FROM tracks")
    suspend fun clearTracks()
}

@Database(entities = [AudioEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun trackDao(): AudioDao
}