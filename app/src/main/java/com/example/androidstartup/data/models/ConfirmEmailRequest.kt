package com.example.androidstartup.data.models

data class ConfirmEmailRequest(
    val token: String,
    val username: String,
)
