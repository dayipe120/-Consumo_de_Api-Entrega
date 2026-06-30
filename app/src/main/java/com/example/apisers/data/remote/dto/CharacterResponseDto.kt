package com.example.apisers.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CastItemDto(
    @Json(name = "person") val person: PersonDto,
    @Json(name = "character") val character: CharacterDto
)

@JsonClass(generateAdapter = true)
data class PersonDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "birthday") val birthday: String?,
    @Json(name = "gender") val gender: String?,
    @Json(name = "country") val country: CountryDto?,
    @Json(name = "image") val image: ImageDto?
)

@JsonClass(generateAdapter = true)
data class CharacterDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "image") val image: ImageDto?
)

@JsonClass(generateAdapter = true)
data class ImageDto(
    @Json(name = "medium") val medium: String?,
    @Json(name = "original") val original: String?
)

@JsonClass(generateAdapter = true)
data class CountryDto(
    @Json(name = "name") val name: String?
)

@JsonClass(generateAdapter = true)
data class SearchPersonResultDto(
    @Json(name = "score") val score: Double,
    @Json(name = "person") val person: PersonDto
)
