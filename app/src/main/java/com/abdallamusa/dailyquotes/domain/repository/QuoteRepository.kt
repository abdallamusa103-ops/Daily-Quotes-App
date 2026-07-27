package com.abdallamusa.dailyquotes.domain.repository

import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.domain.model.Resource

interface QuoteRepository {
    suspend fun getQuotes(): Resource<List<Quote>>
}
