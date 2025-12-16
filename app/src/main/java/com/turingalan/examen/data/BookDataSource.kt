package com.turingalan.examen.data

import com.turingalan.examen.data.model.Book

interface BookDataSource {

    suspend fun searchByTitle(title:String):Result<List<Book>>
    suspend fun readOne(id:String):Result<Book>
    suspend fun saveAll(books:List<Book>)
}