package com.turingalan.examen.data

import com.turingalan.examen.data.model.Book

interface BookDataSource {

    suspend fun searchBooks(query:String):Result<List<Book>>

}