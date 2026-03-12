package com.example.mvi_compose

sealed class UserIntent {
    object LoadUsers : UserIntent()
}