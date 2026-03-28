package com.example.androidstartup.data.dtos

import com.example.androidstartup.domain.models.LoginResponse

data class LoginResponseDto(
    val auth_token: String,
    val refresh_token: String,
) {
    fun toLogin(): LoginResponse {
        return LoginResponse(
            token = auth_token,
            refreshToken = refresh_token,
        )
    }
}
