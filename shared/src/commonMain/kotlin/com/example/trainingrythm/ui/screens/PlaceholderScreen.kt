package com.example.trainingrythm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.trainingrythm.ui.components.AppCard
import com.example.trainingrythm.ui.theme.ThemePreview

@Composable
fun PlaceholderScreen(
    title: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        AppCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Coming soon",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview
@Composable
fun PlaceholderScreenPreview() {
    ThemePreview {
        PlaceholderScreen("Progress")
    }
}