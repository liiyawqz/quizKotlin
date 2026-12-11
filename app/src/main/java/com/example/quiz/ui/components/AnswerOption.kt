package com.example.quiz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.quiz.ui.theme.CorrectGreen
import com.example.quiz.ui.theme.CorrectGreenContainer
import com.example.quiz.ui.theme.WrongRed
import com.example.quiz.ui.theme.WrongRedContainer

/** Как сейчас должен выглядеть вариант ответа. */
enum class AnswerState { Default, Selected, Correct, Wrong }

private data class AnswerColors(
    val container: Color,
    val border: Color,
    val content: Color,
)

/**
 * Один вариант ответа: буква в кружке, текст и отметка после проверки.
 */
@Composable
fun AnswerOption(
    text: String,
    letter: Char,
    state: AnswerState,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = answerColors(state)
    val shape = RoundedCornerShape(12.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.container)
            .border(width = 2.dp, color = colors.border, shape = shape)
            .clickable(enabled = enabled, role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Буква варианта в круге: Box центрирует текст внутри фигуры
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(colors.border),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = letter.toString(),
                color = Color.White,
                style = MaterialTheme.typography.labelLarge,
            )
        }

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = colors.content,
            modifier = Modifier.weight(1f),
        )

        when (state) {
            AnswerState.Correct -> Text("✓", color = CorrectGreen, style = MaterialTheme.typography.headlineSmall)
            AnswerState.Wrong -> Text("✗", color = WrongRed, style = MaterialTheme.typography.headlineSmall)
            else -> Unit
        }
    }
}

@Composable
private fun answerColors(state: AnswerState): AnswerColors {
    val scheme = MaterialTheme.colorScheme
    return when (state) {
        AnswerState.Default -> AnswerColors(scheme.surface, scheme.outline, scheme.onSurface)
        AnswerState.Selected -> AnswerColors(scheme.primary.copy(alpha = 0.12f), scheme.primary, scheme.onSurface)
        AnswerState.Correct -> AnswerColors(CorrectGreenContainer, CorrectGreen, Color(0xFF1B3A1D))
        AnswerState.Wrong -> AnswerColors(WrongRedContainer, WrongRed, Color(0xFF4A1414))
    }
}
