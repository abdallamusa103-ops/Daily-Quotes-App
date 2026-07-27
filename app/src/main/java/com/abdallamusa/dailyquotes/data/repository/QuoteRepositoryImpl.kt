package com.abdallamusa.dailyquotes.data.repository

import com.abdallamusa.dailyquotes.data.remote.ApiService
import com.abdallamusa.dailyquotes.data.remote.safeApiCall
import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.domain.model.Resource
import com.abdallamusa.dailyquotes.domain.repository.QuoteRepository
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : QuoteRepository {

    override suspend fun getQuotes(): Resource<List<Quote>> {
        val result = safeApiCall { apiService.getQuotes() }
        
        return when(result) {
            is Resource.Success -> {
                val quotes = result.data?.quotes?.map { quoteDto ->
                    Quote(
                        id = quoteDto.id,
                        quote = quoteDto.quote,
                        author = quoteDto.author
                    )
                } ?: emptyList()
                Resource.Success(quotes)
            }
            is Resource.Error -> Resource.Error(result.message ?: "Unknown error")
            is Resource.Loading -> Resource.Loading()
        }
    }
}
