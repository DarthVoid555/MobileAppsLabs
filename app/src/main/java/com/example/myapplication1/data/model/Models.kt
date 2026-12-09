package com.example.myapplication1.data.model

import com.google.gson.annotations.SerializedName

data class CharactersResponse(
    val info: PageInfo,
    val results: List<Character>
)

data class PageInfo(
    val count: Int = 0,
    val pages: Int = 0,
    val next: String? = null,   // null => последней страницы достигли
    val prev: String? = null
)

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,        // Human, Alien, ...
    val type: String = "",
    val gender: String = "",
    val image: String,
    val location: Location? = null,
    val episode: List<String> = emptyList()   // список URL эпизодов
)

data class Location(
    val name: String = ""
)

data class Episode(
    val id: Int,
    val name: String,
    val episode: String,        // "S01E01"
    @SerializedName("air_date") val airDate: String = ""
)

/** Готовая модель для экрана персонажа */
data class CharacterDetail(
    val character: Character,
    val episodes: List<Episode>
)