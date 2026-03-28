package com.example.androidstartup.data.repository

import com.example.androidstartup.data.models.ConfirmEmailRequest
import com.example.androidstartup.data.models.ForgotRequest
import com.example.androidstartup.data.models.RegisterProfileRequest
import com.example.androidstartup.data.models.ResetRequest
import com.example.androidstartup.data.network.IMainApi
import okhttp3.ResponseBody
import javax.inject.Inject

class MainRepository
    @Inject
    constructor(
        private val api: IMainApi,
    ) {
        suspend fun forgotPassword(model: ForgotRequest) {
            api.forgotPassword(model)
        }

        suspend fun forgotUsername(model: ForgotRequest) {
            api.forgotUsername(model)
        }

        suspend fun resetPassword(resetPassword: ResetRequest) {
            api.resetPassword(resetPassword)
        }

        suspend fun resetUsername(resetUsername: ResetRequest) {
            api.resetUsername(resetUsername)
        }

        suspend fun privacyPolicy(): ResponseBody {
            return api.privacyPolicy()
        }

        suspend fun usagePolicy(): ResponseBody {
            return api.usagePolicy()
        }

        suspend fun registerProfile(model: RegisterProfileRequest) {
            return api.registerProfile(model)
        }

        suspend fun confirmEmail(model: ConfirmEmailRequest) {
            api.confirmEmail(model)
        }
    }
