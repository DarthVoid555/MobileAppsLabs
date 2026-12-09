package com.example.myapplication1.data.remote

import com.example.myapplication1.data.model.Character
import com.example.myapplication1.data.model.CharactersResponse
import com.example.myapplication1.data.model.Episode
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): CharactersResponse

    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): Character

    // Один эпизод -> приходит объект
    @GET("episode/{id}")
    suspend fun getEpisode(@Path("id") id: Int): Episode

    // Несколько эпизодов через запятую -> приходит массив
    @GET("episode/{ids}")
    suspend fun getEpisodes(@Path("ids") ids: String): List<Episode>
}