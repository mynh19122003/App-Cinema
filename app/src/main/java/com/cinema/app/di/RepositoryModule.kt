package com.cinema.app.di

import com.cinema.app.data.repository.MovieRepositoryImpl
import com.cinema.app.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that binds the concrete [MovieRepositoryImpl]
 * to the abstract [MovieRepository] interface.
 * Installed in SingletonComponent so one instance is shared app-wide.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMovieRepository(
        impl: MovieRepositoryImpl
    ): MovieRepository
}
