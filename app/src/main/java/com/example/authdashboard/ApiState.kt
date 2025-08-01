package com.example.authdashboard

sealed class ApiState {
    object Loading : ApiState()
    data class Success(val data: List<User>) : ApiState()
    data class Error(val msg: String) : ApiState()
}
