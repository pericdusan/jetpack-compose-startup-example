package com.example.androidstartup.presentation.login

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.androidstartup.data.PreferencesManager
import com.example.androidstartup.data.models.LoginRequest
import com.example.androidstartup.domain.use_case.LoginUseCase
import com.example.androidstartup.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class LoginViewModel
    @Inject
    constructor(
        private val useCase: LoginUseCase,
        private val preferencesManager: PreferencesManager,
    ) : ViewModel() {
        private val _state = mutableStateOf(LoginState())
        val state: State<LoginState> = _state

        fun login(
            loginModel: LoginRequest,
            navController: NavController,
            context: Context,
        ) {
            useCase(loginModel).onEach { result ->
                when (result) {
                    is Resource.Success -> {
                        _state.value =
                            LoginState(isLoading = true, "", result.data!!.token)
                        preferencesManager.setToken(result.data.token)
                        preferencesManager.setRefreshToken(result.data.refreshToken)
                    }
                    is Resource.Error -> {
                        _state.value =
                            LoginState(
                                isLoading = false,
                                error = result.message.toString(),
                            )
                    }
                    is Resource.Loading -> {
                        _state.value = LoginState(isLoading = true)
                    }
                }
            }.launchIn(viewModelScope)
        }
    }
