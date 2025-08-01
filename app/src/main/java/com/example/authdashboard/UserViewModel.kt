package com.example.authdashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _userState = MutableStateFlow<ApiState>(ApiState.Loading)
    val userState: StateFlow<ApiState> = _userState

    init {
        fetchUsers()
    }

    private fun fetchUsers() {
        viewModelScope.launch {
            _userState.value = ApiState.Loading
            try {
                val users = repository.getUsers()
                _userState.value = ApiState.Success(users)
            } catch (e: Exception) {
                _userState.value = ApiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
