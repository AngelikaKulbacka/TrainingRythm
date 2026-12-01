package com.example.trainingrythm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.trainingrythm.ui.theme.CardBackground
import com.example.trainingrythm.ui.theme.ThemePreview

private val CardShape = RoundedCornerShape(24.dp)

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .clip(CardShape)
            .background(CardBackground)
            .border(
                width = 1.dp,
                color = CardBackground,
                shape = CardShape
            )
            .padding(20.dp),
        content = content
    )
}

@Preview
@Composable
fun AppCardPreview() {
    ThemePreview {
        AppCard {
            Column {
                println("Card content")
            }
        }
    }
}