package com.example.myapplication1.ui.characters

import com.example.myapplication1.data.model.Character

data class CharactersState(
    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val isLastPage: Boolean = false,
    val error: String? = null
)