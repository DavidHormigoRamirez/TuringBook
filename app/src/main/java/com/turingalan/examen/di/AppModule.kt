package com.turingalan.examen.di


import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.local.BookLocalDatasSource
import com.turingalan.examen.data.remote.BookRemoteDataSource
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.data.repository.BookSolutionRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocalDataSource
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RemoteDataSource
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    //abstract fun bindRepository(repository: BookFakeRepositoryImpl): BookRepository
    abstract fun bindRepository(repository: BookSolutionRepositoryImpl): BookRepository

    @Binds
    @Singleton
    @RemoteDataSource
    abstract fun bindRemoteDataSource(ds: BookRemoteDataSource): BookDataSource

    @Binds
    @Singleton
    @LocalDataSource
    abstract fun bindLocalDataSource(ds: BookLocalDatasSource): BookDataSource

}