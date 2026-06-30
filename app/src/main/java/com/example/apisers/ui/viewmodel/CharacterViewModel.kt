package com.example.apisers.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apisers.domain.usecase.GetAllCharactersUseCase
import com.example.apisers.domain.usecase.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val getAllCharactersUseCase: GetAllCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadAllCharacters()
    }

    fun loadAllCharacters() {
        viewModelScope.launch {
            try {
                _uiState.value = CharacterUiState(isLoading = true)
                val characters = getAllCharactersUseCase()
                _uiState.value = CharacterUiState(characters = characters)
            } catch (e: Exception) {
                _uiState.value = CharacterUiState(
                    errorMessage = e.message ?: "Error desconocido"
                )
            }
        }
    }

    fun searchCharacters(name: String) {
        _searchQuery.value = name
        if (name.isBlank()) {
            loadAllCharacters()
            return
        }
        viewModelScope.launch {
            try {
                _uiState.value = CharacterUiState(isLoading = true)
                val characters = getCharactersUseCase(name)
                _uiState.value = CharacterUiState(characters = characters)
            } catch (e: Exception) {
                _uiState.value = CharacterUiState(
                    errorMessage = "No se encontraron resultados para \"$name\""
                )
            }
        }
    }

    fun getCharactersByName(string: String) {}
}
