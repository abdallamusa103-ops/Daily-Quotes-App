package com.abdallamusa.dailyquotes.domain.repository

import com.abdallamusa.dailyquotes.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): Resource<Unit>
    suspend fun logout()
    val isUserLoggedIn: Flow<Boolean>
}
