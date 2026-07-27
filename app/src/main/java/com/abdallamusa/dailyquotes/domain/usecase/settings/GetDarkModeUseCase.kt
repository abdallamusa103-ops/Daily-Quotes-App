package com.abdallamusa.dailyquotes.domain.usecase.settings

import com.abdallamusa.dailyquotes.data.local.SettingsManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDarkModeUseCase @Inject constructor(
    private val settingsManager: SettingsManager
) {
    operator fun invoke(): Flow<Boolean> {
        return settingsManager.isDarkMode
    }
}
