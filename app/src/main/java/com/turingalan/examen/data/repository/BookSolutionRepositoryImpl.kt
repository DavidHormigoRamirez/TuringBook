package com.turingalan.examen.data.repository

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.di.LocalDataSource
import com.turingalan.examen.di.RemoteDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import javax.inject.Inject

class BookSolutionRepositoryImpl
    @Inject constructor(
        private val scope: CoroutineScope,
        @LocalDataSource private  val local: BookDataSource,
        @RemoteDataSource private val remote: BookDataSource) : BookRepository {
    override suspend fun readOne(id: String): Result<Book> {
        return local.readOne(id)
    }

    override suspend fun observeByQuery(search: String): Flow<Result<List<Book>>> {
        val flow = flow {
            val result = remote.searchByTitle(search)
            if (result.isSuccess) {
                val books = result.getOrNull()!!
                local.saveAll(books)
            }
            emit(result)

        }.shareIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5_000L),
            replay = 1
        )
        return flow
    }
}