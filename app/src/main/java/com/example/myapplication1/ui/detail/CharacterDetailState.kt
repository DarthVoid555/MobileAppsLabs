package com.example.myapplication1.ui.detail

import com.example.myapplication1.data.model.CharacterDetail

data class CharacterDetailState(
    val detail: CharacterDetail? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)