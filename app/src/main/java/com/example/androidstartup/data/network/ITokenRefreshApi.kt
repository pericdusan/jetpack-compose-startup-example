package com.example.androidstartup.data.network

import com.example.androidstartup.data.dtos.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface ITokenRefreshApi {
    @POST("Auth/refresh-token")
    suspend fun refreshToken(
        @Body refreshToken: String,
    ): LoginResponseDto
}
