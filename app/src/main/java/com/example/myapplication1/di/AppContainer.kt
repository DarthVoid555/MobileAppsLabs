package com.example.myapplication1.di

import com.example.myapplication1.data.remote.RickAndMortyApi
import com.example.myapplication1.data.repository.CharacterRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Ручное внедрение зависимостей (manual DI).
 * Контейнер живёт столько же, сколько Application,
 * поэтому Retrofit и Repository — синглтоны на всё приложение.
 */
class AppContainer {

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val api: RickAndMortyApi by lazy {
        retrofit.create(RickAndMortyApi::class.java)
    }

    val characterRepository: CharacterRepository by lazy {
        CharacterRepository(api)
    }
}