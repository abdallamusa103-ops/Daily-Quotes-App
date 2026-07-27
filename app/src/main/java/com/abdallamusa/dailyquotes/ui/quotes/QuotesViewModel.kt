package com.abdallamusa.dailyquotes.ui.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.usecase.quotes.GetQuotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuotesViewModel @Inject constructor(
    private val getQuotesUseCase: GetQuotesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<QuotesUiState>(QuotesUiState.Loading)
    val uiState: StateFlow<QuotesUiState> = _uiState.asStateFlow()

    init {
        loadQuotes()
    }

    fun loadQuotes() {
        viewModelScope.launch {
            _uiState.value = QuotesUiState.Loading
            val result = getQuotesUseCase()
            
            when (result) {
                is Resource.Success -> {
                    val quotes = result.data ?: emptyList()
                    if (quotes.isEmpty()) {
                        _uiState.value = QuotesUiState.Empty
                    } else {
                        _uiState.value = QuotesUiState.Success(quotes)
                    }
                }
                is Resource.Error -> {
                    _uiState.value = QuotesUiState.Error(result.message ?: "Failed to load quotes")
                }
                is Resource.Loading -> _uiState.value = QuotesUiState.Loading
            }
        }
    }
}

sealed class QuotesUiState {
    object Loading : QuotesUiState()
    object Empty : QuotesUiState()
    data class Success(val quotes: List<Quote>) : QuotesUiState()
    data class Error(val message: String) : QuotesUiState()
}
