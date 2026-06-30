package com.example.apisers.ui.viewmodel

import com.example.apisers.domain.model.Character

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val errorMessage: String? = null
)
