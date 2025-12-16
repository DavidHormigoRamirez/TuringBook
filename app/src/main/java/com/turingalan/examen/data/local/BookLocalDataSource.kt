package com.turingalan.examen.data.local

import com.turingalan.examen.common.exception.BookNotFoundException
import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import javax.inject.Inject

class BookLocalDatasSource
@Inject constructor(private val bookDao: BookDao) : BookDataSource{
    override suspend fun searchByTitle(title: String): Result<List<Book>> {
        TODO("Not yet implemented")
    }

    override suspend fun readOne(id: String): Result<Book> {
        val entity = bookDao.readBookById(id)
        entity?.let {
            return Result.success(entity.toModel())
        }
        return Result.failure(BookNotFoundException())
    }

    override suspend fun saveAll(books: List<Book>) {
        val entities = books.toEntity()
        bookDao.insertAll(entities)
    }
}

fun List<Book>.toEntity(): List<BookEntity> {
    return this.map(Book::toEntity)
}

fun Book.toEntity():BookEntity {
    return BookEntity(
        id = this.id,
        title = this.title,
        authorName = this.authors.firstOrNull() ?: "",
        firstPublishYear = this.publicationYear
    )
}

fun BookEntity.toModel():Book {
    return Book(
        id = this.id,
        title = this.title,
        authors = listOf(this.authorName),
        publicationYear = this.firstPublishYear,
    )
}