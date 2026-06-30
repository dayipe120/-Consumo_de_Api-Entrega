package com.example.apisers.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apisers.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterDetailUiState())
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    private var loadedId: Int = -1

    fun loadCharacter(id: Int) {
        if (id == loadedId) return
        loadedId = id
        viewModelScope.launch {
            try {
                _uiState.value = CharacterDetailUiState(isLoading = true)
                val character = repository.getCharacterById(id)
                _uiState.value = CharacterDetailUiState(character = character)
            } catch (e: Exception) {
                _uiState.value = CharacterDetailUiState(
                    errorMessage = e.message ?: "Error al cargar personaje"
                )
            }
        }
    }
}