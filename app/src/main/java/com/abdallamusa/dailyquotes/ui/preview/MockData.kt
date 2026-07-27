package com.abdallamusa.dailyquotes.ui.preview

import com.abdallamusa.dailyquotes.domain.model.Quote

object MockData {
    val quotes = listOf(
        Quote(
            id = 1,
            quote = "The only limit to our realization of tomorrow is our doubts of today.",
            author = "Franklin D. Roosevelt"
        ),
        Quote(
            id = 2,
            quote = "Do what you can, with what you have, where you are.",
            author = "Theodore Roosevelt"
        ),
        Quote(
            id = 3,
            quote = "Everything you’ve ever wanted is on the other side of fear.",
            author = "George Addair"
        ),
        Quote(
            id = 4,
            quote = "Success is not final, failure is not fatal: it is the courage to continue that counts.",
            author = "Winston Churchill"
        )
    )
}
