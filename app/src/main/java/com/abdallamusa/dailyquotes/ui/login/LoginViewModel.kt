package com.abdallamusa.dailyquotes.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun onUsernameChange(newValue: String) {
        _username.value = newValue
    }

    fun onPasswordChange(newValue: String) {
        _password.value = newValue
    }

    fun login() {
        if (username.value.isBlank() || password.value.isBlank()) {
            _loginState.value = LoginState.Error("Please enter username and password")
            return
        }

        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            val result = loginUseCase(username.value, password.value)
            
            when(result) {
                is Resource.Success -> _loginState.value = LoginState.Success
                is Resource.Error -> _loginState.value = LoginState.Error(result.message ?: "Login failed")
                is Resource.Loading -> _loginState.value = LoginState.Loading
            }
        }
    }
}

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}
