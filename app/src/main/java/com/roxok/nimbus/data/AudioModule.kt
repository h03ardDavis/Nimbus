package com.roxok.nimbus.data

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Singleton


import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AudioModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideAudioDao(database: AppDatabase): AudioDao {
        return database.trackDao()
    }

    @Provides
    @Singleton
    fun provideAudio(
        @ApplicationContext context: Context,
        mediaReader: MediaReader,
        audioDao: AudioDao
    ): AudioFileRepository {
        return AudioFileRepositoryImpl(context, mediaReader, audioDao)
    }

}