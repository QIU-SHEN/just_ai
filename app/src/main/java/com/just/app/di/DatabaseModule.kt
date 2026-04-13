package com.just.app.di

import android.content.Context
import androidx.room.Room
import com.just.app.data.local.JustDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): JustDatabase {
        return Room.databaseBuilder(
            context,
            JustDatabase::class.java,
            "just_database.db"
        ).build()
    }

    @Provides
    fun provideTagDao(database: JustDatabase) = database.tagDao()

    @Provides
    fun provideOutlineNodeDao(database: JustDatabase) = database.outlineNodeDao()

    @Provides
    fun provideTimeBlockDao(database: JustDatabase) = database.timeBlockDao()
}
