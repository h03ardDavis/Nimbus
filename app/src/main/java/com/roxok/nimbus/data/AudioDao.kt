package com.roxok.nimbus.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import kotlinx.coroutines.flow.Flow



@Dao
interface AudioDao {
    @Query("SELECT * FROM metadata_table ORDER BY id")
    fun getAll(): Flow<List<AudioFile>>

    @Query("DELETE FROM metadata_table")
    suspend fun clearTracks()

    @Insert
    suspend fun insertAll(tracks: List<AudioFile>)

}

@Database(entities = [AudioFile::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
    abstract fun trackDao(): AudioDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase{
            synchronized(this){
                var instance = INSTANCE
                if (instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "nimbus_database"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}