package com.example.androidstartup.data.network

import android.content.Context
import com.example.androidstartup.data.PreferencesManager
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*

class RemoteDataSource {
    companion object {
        private const val BASE_URL = ""
    }

    fun <Api> buildApi(
        api: Class<Api>,
        context: Context,
    ): Api {
        val tokenAuthenticator = TokenAuthenticator(context, buildTokenApi())
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(getRetrofitClient(context, tokenAuthenticator))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(api)
    }

    fun buildAuthApi(api: Class<IAuthApi>): IAuthApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(
                OkHttpClient().newBuilder()
                    .addInterceptor { chain ->
                        val request =
                            chain.request().newBuilder()
                                .addHeader(
                                    "Accept-Language",
                                    if (Locale.getDefault().language == "bs") {
                                        "ba"
                                    } else {
                                        Locale.getDefault().language
                                    },
                                )
                                .build()
                        chain.proceed(request)
                    }
                    .addInterceptor(
                        HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY),
                    )
                    .build(),
            )
            .build()
            .create(api)
    }

    private fun buildTokenApi(): ITokenRefreshApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(getRetrofitClient())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ITokenRefreshApi::class.java)
    }

    private fun getRetrofitClient(
        context: Context? = null,
        authenticator: Authenticator? = null,
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                var token: String? = null
                runBlocking {
                    context?.let {
                        token = PreferencesManager(context).getToken()
                    }
                    if (!token.isNullOrEmpty()) {
                        val authorized =
                            chain.request().newBuilder()
                                .addHeader("Authorization", token!!)
                                .addHeader(
                                    "Accept-Language",
                                    if (Locale.getDefault().language == "bs") {
                                        "ba"
                                    } else {
                                        Locale.getDefault().language
                                    },
                                )
                                .build()
                        chain.proceed(authorized)
                    } else {
                        val notAuthorized =
                            chain.request().newBuilder()
                                .addHeader(
                                    "Accept-Language",
                                    if (Locale.getDefault().language == "bs") {
                                        "ba"
                                    } else {
                                        Locale.getDefault().language
                                    },
                                )
                                .build()
                        chain.proceed(notAuthorized)
                    }
                }
            }.also { client ->
                val logging = HttpLoggingInterceptor()
                logging.setLevel(HttpLoggingInterceptor.Level.BODY)
                client.addInterceptor(logging)
                authenticator?.let {
                    client.authenticator(authenticator)
                }
            }.build()
    }
}
