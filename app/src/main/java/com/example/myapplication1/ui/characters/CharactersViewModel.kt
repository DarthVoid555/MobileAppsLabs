package com.example.myapplication1.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.myapplication1.MyApplication
import com.example.myapplication1.data.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersState())
    val uiState: StateFlow<CharactersState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var isFetching = false

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (isFetching || _uiState.value.isLastPage) return
        isFetching = true
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            try {
                val response = repository.getCharactersPage(currentPage)
                _uiState.update { state ->
                    state.copy(
                        characters = state.characters + response.results,
                        isLoading = false,
                        isLastPage = response.info.next == null
                    )
                }
                currentPage++
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = e.message ?: "Ошибка загрузки")
                }
            } finally {
                isFetching = false
            }
        }
    }

    fun retry() {
        _uiState.update { it.copy(error = null) }
        loadNextPage()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as MyApplication
                CharactersViewModel(app.container.characterRepository)
            }
        }
    }
}