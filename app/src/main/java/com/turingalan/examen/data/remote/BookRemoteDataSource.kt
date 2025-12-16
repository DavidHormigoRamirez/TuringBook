package com.turingalan.examen.data.remote

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import java.lang.RuntimeException
import javax.inject.Inject

class BookRemoteDataSource
@Inject constructor(
    private val api: BookApi): BookDataSource {
    override suspend fun searchByTitle(title: String): Result<List<Book>> {
        val query = createQuery(title)
        val response = api.searchBooksByTitle(query)
        if (response.isSuccessful) {
            val books = response.body()!!.toModel()
            return Result.success(books)
        }
        return Result.failure(RuntimeException())
    }

    override suspend fun readOne(id: String): Result<Book> {
        TODO("Not yet implemented")
    }

    override suspend fun saveAll(books: List<Book>) {
        TODO("Not yet implemented")
    }

}

fun SearchResponse.toModel():List<Book> {
    return this.docs.map(DocResponse::toModel)
}

fun DocResponse.toModel():Book {
    return Book(
        id = this.key,
        title = this.title,
        authors = this.authorName ?: listOf(),
        publicationYear = this.firstPublishYear,
    )
}