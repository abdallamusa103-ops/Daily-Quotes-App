package com.abdallamusa.dailyquotes.data.remote

import com.abdallamusa.dailyquotes.data.remote.dto.LoginRequest
import com.abdallamusa.dailyquotes.data.remote.dto.LoginResponse
import com.abdallamusa.dailyquotes.data.remote.dto.QuotesResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("quotes")
    suspend fun getQuotes(): Response<QuotesResponse>
}
