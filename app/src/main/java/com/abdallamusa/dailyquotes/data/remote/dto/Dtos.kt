package com.abdallamusa.dailyquotes.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val id: Int,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val gender: String,
    val image: String,
    @SerializedName("accessToken") val token: String
)

data class QuoteDto(
    val id: Int,
    val quote: String,
    val author: String
)

data class QuotesResponse(
    val quotes: List<QuoteDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
