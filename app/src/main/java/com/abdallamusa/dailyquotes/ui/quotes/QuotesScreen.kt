package com.abdallamusa.dailyquotes.ui.quotes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.ui.components.QuoteCard
import com.abdallamusa.dailyquotes.ui.preview.MockData
import com.abdallamusa.dailyquotes.ui.theme.DailyQuotesTheme
import com.abdallamusa.dailyquotes.ui.theme.DarkSurface
import com.abdallamusa.dailyquotes.ui.theme.LightText
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun QuotesScreen(
    onNavigateToSettings: () -> Unit,
    viewModel: QuotesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    QuotesScreenContent(
        uiState = uiState,
        onNavigateToSettings = onNavigateToSettings,
        onRetry = { viewModel.loadQuotes() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuotesScreenContent(
    uiState: QuotesUiState,
    onNavigateToSettings: () -> Unit,
    onRetry: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Daily Quotes", fontWeight = FontWeight.Bold ) },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (uiState) {
                is QuotesUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is QuotesUiState.Empty -> {
                    Text(
                        "No quotes found.",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                is QuotesUiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            uiState.message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = onRetry) {
                            Text("Retry")
                        }
                    }
                }
                is QuotesUiState.Success -> {
                    val quotes = uiState.quotes
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(quotes) { quote ->
                            QuoteCard(quote)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewQuotesScreen() {
    DailyQuotesTheme {
        QuotesScreenContent(
            uiState = QuotesUiState.Success(MockData.quotes),
            onNavigateToSettings = {},
            onRetry = {}
        )
    }
}
