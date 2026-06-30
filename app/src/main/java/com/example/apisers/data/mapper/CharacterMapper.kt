package com.example.apisers.data.mapper

import com.example.apisers.data.remote.dto.CastItemDto
import com.example.apisers.data.remote.dto.PersonDto
import com.example.apisers.domain.model.Character

fun CastItemDto.toDomain(): Character {
    // Prioriza imagen de la persona (actor), que casi siempre existe
    val imagen = person.image?.original
        ?: person.image?.medium
        ?: character.image?.original
        ?: character.image?.medium
        ?: ""

    return Character(
        id = person.id,
        name = character.name,
        status = person.name,
        species = person.gender ?: "—",
        gender = person.birthday ?: "—",
        originName = person.country?.name ?: "—",
        locationName = character.name,
        image = imagen
    )
}

fun PersonDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = name,
        species = gender ?: "—",
        gender = birthday ?: "—",
        originName = country?.name ?: "—",
        locationName = "—",
        image = image?.original ?: image?.medium ?: ""
    )
}
