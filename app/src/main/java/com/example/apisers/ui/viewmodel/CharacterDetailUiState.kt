package com.example.apisers.ui.viewmodel

import com.example.apisers.domain.model.Character

data class CharacterDetailUiState(
    val isLoading: Boolean = false,
    val character: Character? = null,
    val errorMessage: String? = null
)
