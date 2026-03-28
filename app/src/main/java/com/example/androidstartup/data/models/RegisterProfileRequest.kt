package com.example.androidstartup.data.models

data class RegisterProfileRequest(
    val clientUri: String,
    val email: String,
    val password: String,
    val username: String,
)
