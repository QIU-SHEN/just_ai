package com.just.app.di

import com.just.app.data.repository.OutlineRepository
import com.just.app.data.repository.OutlineRepositoryImpl
import com.just.app.data.repository.TagRepository
import com.just.app.data.repository.TagRepositoryImpl
import com.just.app.data.repository.TimetableRepository
import com.just.app.data.repository.TimetableRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTagRepository(impl: TagRepositoryImpl): TagRepository

    @Binds
    @Singleton
    abstract fun bindOutlineRepository(impl: OutlineRepositoryImpl): OutlineRepository

    @Binds
    @Singleton
    abstract fun bindTimetableRepository(impl: TimetableRepositoryImpl): TimetableRepository
}
