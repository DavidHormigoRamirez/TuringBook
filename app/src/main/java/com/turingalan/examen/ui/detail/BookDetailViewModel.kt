package com.turingalan.examen.ui.detail

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.turingalan.examen.R
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.ui.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailViewModel @Inject constructor (
    private val repository: BookRepository,
    @ApplicationContext private val context: Context,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState>
        get() = _uiState.asStateFlow()

    init {
        val route = savedStateHandle.toRoute<Routes.Detail>()
        viewModelScope.launch {
            val result = repository.readOne(route.id)
            if (result.isSuccess) {
                val book = result.getOrNull()!!
                _uiState.value = book.toDetailUiState(
                    context.getString(
                    R.string.unknown
                ))
            }

        }
    }
}

data class DetailUiState(
    val id:String = "",
    val title:String = "",
    val publicationYear:String = "",
    val authors: List<String> = listOf(),
)

fun Book.toDetailUiState(unknownPublicationYear:String=""): DetailUiState {
    return DetailUiState(
        id = this.id,
        title = this.title,
        publicationYear =  if (this.publicationYear > 0)
            publicationYear.toString()
        else unknownPublicationYear,
        authors = this.authors
    )
}