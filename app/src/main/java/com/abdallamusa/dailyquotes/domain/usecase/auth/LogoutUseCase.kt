package com.abdallamusa.dailyquotes.domain.usecase.auth

import com.abdallamusa.dailyquotes.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke() {
        authRepository.logout()
    }
}
