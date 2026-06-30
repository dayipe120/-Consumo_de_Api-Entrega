package com.example.apisers.domain.repository

import com.example.apisers.domain.model.Character

interface CharacterRepository {
    suspend fun getAllCharacters(page: Int = 1): List<Character>
    suspend fun getCharactersByName(name: String): List<Character>
    suspend fun getCharacterById(id: Int): Character
}
