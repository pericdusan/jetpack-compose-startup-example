package com.example.androidstartup.di

import android.content.Context
import com.example.androidstartup.App
import com.example.androidstartup.data.PreferencesManager
import com.example.androidstartup.data.network.IAuthApi
import com.example.androidstartup.data.network.IMainApi
import com.example.androidstartup.data.network.ITokenRefreshApi
import com.example.androidstartup.data.network.RemoteDataSource
import com.example.androidstartup.data.repository.AuthRepository
import com.example.androidstartup.data.repository.MainRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun provideApplication(
        @ApplicationContext app: Context,
    ): App {
        return app as App
    }

    @Provides
    fun provideRemoteDataSource(): RemoteDataSource {
        return RemoteDataSource()
    }

    @Singleton
    @Provides
    fun provideTokenRefreshApi(
        remoteDataSource: RemoteDataSource,
        @ApplicationContext context: Context,
    ): ITokenRefreshApi {
        return remoteDataSource.buildApi(ITokenRefreshApi::class.java, context)
    }

    @Singleton
    @Provides
    fun provideAPI(
        remoteDataSource: RemoteDataSource,
        @ApplicationContext context: Context,
    ): IMainApi {
        return remoteDataSource.buildApi(IMainApi::class.java, context)
    }

    @Singleton
    @Provides
    fun providePreferences(
        @ApplicationContext context: Context,
    ): PreferencesManager {
        return PreferencesManager(context)
    }

    @Singleton
    @Provides
    fun provideAuthApi(remoteDataSource: RemoteDataSource): IAuthApi {
        return remoteDataSource.buildAuthApi(IAuthApi::class.java)
    }

    @Singleton
    @Provides
    fun provideAuthRepository(authApi: IAuthApi): AuthRepository {
        return AuthRepository(authApi)
    }

    @Singleton
    @Provides
    fun provideMainRepository(api: IMainApi): MainRepository {
        return MainRepository(api)
    }
}
