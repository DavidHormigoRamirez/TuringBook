package com.turingalan.examen.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [BookEntity::class],
    version = 2
)
abstract class LibraryDatabase: RoomDatabase() {
    abstract fun bookDao(): BookDao
}