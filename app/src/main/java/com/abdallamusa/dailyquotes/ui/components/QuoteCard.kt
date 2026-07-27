package com.abdallamusa.dailyquotes.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abdallamusa.dailyquotes.domain.model.Quote
import com.abdallamusa.dailyquotes.ui.preview.MockData
import com.abdallamusa.dailyquotes.ui.theme.DailyQuotesTheme
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.abs

@Composable
fun QuoteCard(quote: Quote) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                "❞",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = quote.quote,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Determine a distinct color for the avatar based on author name
                val avatarColors = listOf(
                    Color(0xFFE57373), Color(0xFFF06292), Color(0xFFBA68C8),
                    Color(0xFF9575CD), Color(0xFF7986CB), Color(0xFF64B5F6),
                    Color(0xFF4FC3F7), Color(0xFF4DD0E1), Color(0xFF4DB6AC),
                    Color(0xFF81C784), Color(0xFFAED581), Color(0xFFFF8A65)
                )
                val colorIndex = abs(quote.author.hashCode()) % avatarColors.size
                val avatarColor = avatarColors[colorIndex]
                
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(avatarColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        quote.author.firstOrNull()?.toString()?.uppercase() ?: "",
                        fontSize = 12.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = quote.author,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewQuoteCard() {
    DailyQuotesTheme {
        QuoteCard(quote = MockData.quotes[0])
    }
}
