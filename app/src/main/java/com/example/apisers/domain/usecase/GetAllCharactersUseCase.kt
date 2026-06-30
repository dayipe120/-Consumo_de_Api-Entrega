package com.example.apisers.domain.usecase

import com.example.apisers.domain.model.Character
import com.example.apisers.domain.repository.CharacterRepository
import javax.inject.Inject

class GetAllCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(page: Int = 1): List<Character> {
        return repository.getAllCharacters(page)
    }
}
