package com.example.androidstartup.data.repository

import com.example.androidstartup.data.dtos.LoginResponseDto
import com.example.androidstartup.data.models.LoginRequest
import com.example.androidstartup.data.network.IAuthApi
import javax.inject.Inject

class AuthRepository
    @Inject
    constructor(
        private val api: IAuthApi,
    ) {
        suspend fun login(login: LoginRequest): LoginResponseDto {
            return api.login(login)
        }
    }
