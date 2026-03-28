package com.example.androidstartup.data.network

import com.example.androidstartup.data.models.ConfirmEmailRequest
import com.example.androidstartup.data.models.ForgotRequest
import com.example.androidstartup.data.models.RegisterProfileRequest
import com.example.androidstartup.data.models.ResetRequest
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Streaming

interface IMainApi {
    @POST("Auth/forgot-password")
    suspend fun forgotPassword(
        @Body requestModel: ForgotRequest,
    )

    @POST("Auth/forgot-username")
    suspend fun forgotUsername(
        @Body requestModel: ForgotRequest,
    )

    @POST("Auth/reset-password")
    suspend fun resetPassword(
        @Body resetPassword: ResetRequest,
    )

    @POST("Auth/reset-username")
    suspend fun resetUsername(
        @Body resetUsername: ResetRequest,
    )

    @Streaming
    @POST("PrivacyPolicy")
    suspend fun privacyPolicy(): ResponseBody

    @Streaming
    @POST("UsagePolicy")
    suspend fun usagePolicy(): ResponseBody

    @POST("Auth/register-profile")
    suspend fun registerProfile(
        @Body model: RegisterProfileRequest,
    )

    @POST("Auth/confirm-email")
    suspend fun confirmEmail(
        @Body model: ConfirmEmailRequest,
    )
}
