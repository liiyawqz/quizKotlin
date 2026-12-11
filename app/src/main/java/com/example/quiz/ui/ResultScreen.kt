package com.example.quiz.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ResultScreen(
    score: Int,
    total: Int,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val percent = score * 100 / total

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Викторина завершена", style = MaterialTheme.typography.headlineSmall)

            // Счёт в круглой рамке
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .border(width = 8.dp, color = MaterialTheme.colorScheme.primary, shape = CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text("$score / $total", style = MaterialTheme.typography.headlineLarge)
            }

            Text(
                text = "Правильных ответов: $percent%",
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = resultMessage(percent),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
            ) {
                Text("Пройти заново", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

private fun resultMessage(percent: Int): String = when {
    percent >= 80 -> "Отличный результат!"
    percent >= 50 -> "Хорошо, но кое-что стоит повторить."
    else -> "Стоит повторить материал и попробовать ещё раз."
}
