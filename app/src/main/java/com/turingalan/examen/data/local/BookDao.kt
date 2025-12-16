package com.turingalan.examen.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.IGNORE
import androidx.room.Query

@Dao
interface BookDao {
    @Query("SELECT * FROM book WHERE id = :id")
    suspend fun readBookById(id:String):BookEntity?

    @Insert(onConflict = IGNORE)
    suspend fun insertAll(books:List<BookEntity>)
}