package com.example.dependecyinjection.data.di

import com.example.dependecyinjection.data.repository.MyRepositoryImplementation
import com.example.dependecyinjection.domain.repository.MyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract  class RepositoryModule {
    //binds for generating lesser code
    //we do need the provide annotation
    @Binds
    @Singleton
    abstract fun bindMyRepository(
        myRepositoryImplementation: MyRepositoryImplementation
    ): MyRepository
}