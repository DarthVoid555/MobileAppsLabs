package com.example.myapplication1.data.repository

import com.example.myapplication1.data.model.CharacterDetail
import com.example.myapplication1.data.model.CharactersResponse
import com.example.myapplication1.data.remote.RickAndMortyApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CharacterRepository(private val api: RickAndMortyApi) {

    suspend fun getCharactersPage(page: Int): CharactersResponse =
        withContext(Dispatchers.IO) {
            api.getCharacters(page)
        }

    suspend fun getCharacterDetail(id: Int): CharacterDetail =
        withContext(Dispatchers.IO) {
            val character = api.getCharacter(id)

            // "https://rickandmortyapi.com/api/episode/28" -> 28
            val episodeIds = character.episode.mapNotNull { url ->
                url.substringAfterLast("/").toIntOrNull()
            }

            val episodes = when {
                episodeIds.isEmpty() -> emptyList()
                // при одном id API возвращает объект, а не массив
                episodeIds.size == 1 -> listOf(api.getEpisode(episodeIds.first()))
                else -> api.getEpisodes(episodeIds.joinToString(","))
            }.sortedBy { it.episode }

            CharacterDetail(character = character, episodes = episodes)
        }
}