package com.abdallamusa.dailyquotes.domain.usecase.settings

import com.abdallamusa.dailyquotes.data.local.SettingsManager
import javax.inject.Inject

class SetDarkModeUseCase @Inject constructor(
    private val settingsManager: SettingsManager
) {
    suspend operator fun invoke(enabled: Boolean) {
        settingsManager.setDarkMode(enabled)
    }
}
