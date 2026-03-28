package com.example.androidstartup.data.network

import com.example.androidstartup.data.dtos.LoginResponseDto
import com.example.androidstartup.data.models.LoginRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface IAuthApi {
    @POST("Auth/login")
    suspend fun login(
        @Body login: LoginRequest,
    ): LoginResponseDto
}
