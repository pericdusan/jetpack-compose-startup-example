package com.example.androidstartup.domain.use_case

import android.annotation.SuppressLint
import android.util.Log
import com.example.androidstartup.data.models.LoginRequest
import com.example.androidstartup.data.repository.AuthRepository
import com.example.androidstartup.domain.models.ErrorModel
import com.example.androidstartup.domain.models.LoginResponse
import com.example.androidstartup.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class LoginUseCase
    @Inject
    constructor(
        private val repository: AuthRepository,
    ) {
        @SuppressLint("SuspiciousIndentation")
        operator fun invoke(login: LoginRequest): Flow<Resource<LoginResponse>> =
            flow {
                try {
                    emit(Resource.Loading<LoginResponse>())
                    val resp = repository.login(login)
                    emit(Resource.Success<LoginResponse>(resp.toLogin()))
                } catch (e: HttpException) {
                    val gson = Gson()
                    val type = object : TypeToken<ErrorModel>() {}.type
                    val errorResponse: ErrorModel? =
                        gson.fromJson(
                            e.response()?.errorBody()!!.charStream(),
                            type,
                        )
                    emit(
                        Resource.Error<LoginResponse>(
                            errorResponse?.message ?: "An unexpected error occurred",
                        ),
                    )
                } catch (e: IOException) {
                    Log.d("TAG use case -- ", e.toString())

                    emit(
                        Resource.Error<LoginResponse>(
                            "Couldn't reach server. Check your internet connection.",
                        ),
                    )
                }
            }
    }
