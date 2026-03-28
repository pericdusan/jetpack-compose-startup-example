package com.example.androidstartup.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidstartup.util.Constants
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = Constants.DATASTORE_NAME,
)

@Singleton
class PreferencesManager
    @Inject
    constructor(
        @ApplicationContext context: Context,
    ) {
        private val localDataStore = context.dataStore
        val preferencesFlow =
            localDataStore.data
                .catch { exception ->
                    if (exception is IOException) {
                        emit(emptyPreferences())
                    } else {
                        throw exception
                    }
                }.map { preferences ->
                    val token = preferences[PreferencesKeys.TOKEN] ?: ""
                    val refreshToken = preferences[PreferencesKeys.REFRESH_TOKEN] ?: ""
                    val username = preferences[PreferencesKeys.USER_NAME] ?: ""
                    val userEmail = preferences[PreferencesKeys.USER_EMAIL] ?: ""
                    val userPicture = preferences[PreferencesKeys.USER_PICTURE] ?: ""
                    val isDarkTheme = preferences[PreferencesKeys.IS_DARK_THEME] ?: false
                    val role = preferences[PreferencesKeys.ROLE] ?: "Basic"

                    DevicePreferences(
                        token = token,
                        refreshToken = refreshToken,
                        username = username,
                        userEmail = userEmail,
                        userPicture = userPicture,
                        isDarkTheme = isDarkTheme,
                        role = role,
                    )
                }

        suspend fun setToken(token: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.TOKEN] = "Bearer $token"
            }
        }

        suspend fun setRefreshToken(token: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.REFRESH_TOKEN] = token
            }
        }

        suspend fun setUsername(username: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.USER_NAME] = username
            }
        }

        suspend fun setUserEmail(email: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.USER_EMAIL] = email
            }
        }

        suspend fun setEmail(email: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.USER_EMAIL] = email
            }
        }

        suspend fun setPicture(picture: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.USER_PICTURE] = picture
            }
        }

        suspend fun clear() {
            localDataStore.edit { it.clear() }
        }

        suspend fun getToken(): String {
            return preferencesFlow.first().token
        }

        suspend fun getRefreshToken(): String {
            return preferencesFlow.first().refreshToken
        }

        suspend fun getIsDarkTheme(): Boolean {
            return preferencesFlow.first().isDarkTheme
        }

        suspend fun setRole(role: String) {
            localDataStore.edit { preferences ->
                preferences[PreferencesKeys.ROLE] = role
            }
        }

        private object PreferencesKeys {
            val TOKEN = stringPreferencesKey(name = "token")
            val REFRESH_TOKEN = stringPreferencesKey(name = "refreshToken")
            val USER_NAME = stringPreferencesKey(name = "username")
            val USER_EMAIL = stringPreferencesKey(name = "userEmail")
            val USER_PICTURE = stringPreferencesKey(name = "userPicture")
            val IS_DARK_THEME = booleanPreferencesKey(name = "isDarkTheme")
            val ROLE = stringPreferencesKey("role")
        }
    }
