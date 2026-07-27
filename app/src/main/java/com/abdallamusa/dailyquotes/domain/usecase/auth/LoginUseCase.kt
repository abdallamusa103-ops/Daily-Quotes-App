package com.abdallamusa.dailyquotes.domain.usecase.auth

import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Resource<Unit> {
        return authRepository.login(username, password)
    }
}
