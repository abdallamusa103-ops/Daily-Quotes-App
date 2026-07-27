package com.abdallamusa.dailyquotes.data.repository

import com.abdallamusa.dailyquotes.data.local.TokenManager
import com.abdallamusa.dailyquotes.data.remote.ApiService
import com.abdallamusa.dailyquotes.data.remote.dto.LoginRequest
import com.abdallamusa.dailyquotes.data.remote.safeApiCall
import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) : AuthRepository {

    private val _isUserLoggedIn = MutableStateFlow(tokenManager.getToken() != null)
    override val isUserLoggedIn: Flow<Boolean> = _isUserLoggedIn

    override suspend fun login(username: String, password: String): Resource<Unit> {
        val request = LoginRequest(username, password)
        val result = safeApiCall { apiService.login(request) }

        return when(result) {
            is Resource.Success -> {
                val token = result.data?.token
                if (token != null) {
                    tokenManager.saveToken(token)
                    _isUserLoggedIn.value = true
                    Resource.Success(Unit)
                } else {
                    Resource.Error("Token missing in response")
                }
            }
            is Resource.Error -> Resource.Error(result.message ?: "Login failed")
            is Resource.Loading -> Resource.Loading()
        }
    }

    override suspend fun logout() {
        tokenManager.clearToken()
        _isUserLoggedIn.value = false
    }
}
