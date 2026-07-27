package com.abdallamusa.dailyquotes.di

import com.abdallamusa.dailyquotes.data.repository.AuthRepositoryImpl
import com.abdallamusa.dailyquotes.data.repository.QuoteRepositoryImpl
import com.abdallamusa.dailyquotes.domain.repository.AuthRepository
import com.abdallamusa.dailyquotes.domain.repository.QuoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindQuoteRepository(
        quoteRepositoryImpl: QuoteRepositoryImpl
    ): QuoteRepository
}
