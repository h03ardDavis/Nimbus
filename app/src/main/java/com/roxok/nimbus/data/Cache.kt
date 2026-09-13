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



@Dao
interface AudioDao {
    @Query("SELECT * FROM tracks")
    fun getTracks(): Flow<List<AudioFile>>

    @Query("DELETE FROM tracks")
    suspend fun clearTracks()
}

@Database(entities = [AudioFile::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun trackDao(): AudioDao
}