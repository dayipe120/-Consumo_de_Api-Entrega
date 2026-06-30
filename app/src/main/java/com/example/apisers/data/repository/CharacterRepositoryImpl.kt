package com.example.apisers.data.repository

import com.example.apisers.data.mapper.toDomain
import com.example.apisers.data.remote.api.CharacterApiService
import com.example.apisers.data.remote.dto.SearchPersonResultDto
import com.example.apisers.domain.model.Character
import com.example.apisers.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharacterApiService
) : CharacterRepository {

    override suspend fun getAllCharacters(page: Int): List<Character> {
        return api.getAllCharacters()
            .map { it.toDomain() }
            .distinctBy { it.id }
    }

    override suspend fun getCharactersByName(name: String): List<Character> {
        val results: List<SearchPersonResultDto> = api.searchCharacters(name)
        return results.map { it.person.toDomain() }
    }

    override suspend fun getCharacterById(id: Int): Character {
        return api.getCharacterById(id).toDomain()
    }
}
