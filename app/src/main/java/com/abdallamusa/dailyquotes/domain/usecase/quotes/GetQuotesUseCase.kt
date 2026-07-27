package com.abdallamusa.dailyquotes.domain.usecase.quotes

import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.repository.QuoteRepository
import javax.inject.Inject

class GetQuotesUseCase @Inject constructor(
    private val quoteRepository: QuoteRepository
) {
    suspend operator fun invoke(): Resource<List<Quote>> {
        return quoteRepository.getQuotes()
    }
}
