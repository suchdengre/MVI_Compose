package com.example.mvi_compose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val _state = MutableStateFlow(UserState())
    val state = _state.asStateFlow()

    fun processIntent(intent: UserIntent) {
        when (intent) {
            UserIntent.LoadUsers -> loadUsers()
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {

            // Loading state
            _state.value = _state.value.copy(isLoading = true)

            delay(2000) // fake API

            // Success state
            _state.value = UserState(
                isLoading = false,
                users = listOf("Ram", "Siya", "Krishna")
            )
        }
    }
}