package com.turingalan.examen.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.turingalan.examen.data.local.BookDao
import com.turingalan.examen.data.local.LibraryDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): LibraryDatabase {
        return Room.databaseBuilder(context = context,
            klass = LibraryDatabase::class.java,
            name = "turin-library"

        ).build()

    }

    @Singleton
    @Provides
    fun provideBookDao(db: LibraryDatabase): BookDao {
        return db.bookDao()
    }
}