package com.example.mvi_compose

data class UserState(
    val isLoading: Boolean = false,
    val users: List<String> = emptyList(),
    val error: String? = null
)