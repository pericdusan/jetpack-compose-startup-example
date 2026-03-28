package com.example.androidstartup.domain.models

data class LoginResponse(
    val token: String,
    val refreshToken: String,
)
