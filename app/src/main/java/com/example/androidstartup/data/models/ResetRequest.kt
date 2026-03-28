package com.example.androidstartup.data.models

data class ResetRequest(
    val confirmedPassword: String,
    var email: String,
    val password: String,
    val token: String,
)
