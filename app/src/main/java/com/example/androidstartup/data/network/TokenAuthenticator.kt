package com.example.androidstartup.data.network

import android.content.Context
import com.example.androidstartup.data.PreferencesManager
import com.example.androidstartup.domain.models.LoginResponse
import com.example.androidstartup.util.Resource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class TokenAuthenticator
    @Inject
    constructor(
        context: Context,
        private val tokenRefreshApi: ITokenRefreshApi,
    ) : Authenticator {
        private val appContext = context.applicationContext
        private val preferencesManager = PreferencesManager(appContext)

        override fun authenticate(
            route: Route?,
            response: Response,
        ): Request? {
            return runBlocking {
                when (val tokenResponse = getUpdatedToken()) {
                    is Resource.Success<LoginResponse> -> {
                        preferencesManager.setToken(tokenResponse.data!!.token)
                        preferencesManager.setRefreshToken(tokenResponse.data.refreshToken)
                        response.request.newBuilder()
                            .header("Authorization", "Bearer ${tokenResponse.data.token}")
                            .build()
                    }
                    else -> null
                }
            }
        }

        private suspend fun getUpdatedToken(): Resource<LoginResponse> {
            val refreshToken = preferencesManager.preferencesFlow.first().refreshToken
            return try {
                val resp = tokenRefreshApi.refreshToken(refreshToken)
                Resource.Success<LoginResponse>(resp.toLogin())
            } catch (e: HttpException) {
                Resource.Error<LoginResponse>(
                    e.localizedMessage ?: "An unexpected error occured",
                )
            } catch (e: IOException) {
                Resource.Error<LoginResponse>(
                    e.localizedMessage ?: "An unexpected error occured",
                )
            }
        }
    }
