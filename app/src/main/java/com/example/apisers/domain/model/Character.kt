package com.example.apisers.domain.model

data class Character(
    val id: Int,
    val name: String,        // nombre del personaje
    val status: String,      // nombre del actor/actriz
    val species: String,     // género
    val gender: String,      // fecha de nacimiento
    val originName: String,  // país de origen
    val locationName: String,// personaje que interpreta
    val image: String
)
