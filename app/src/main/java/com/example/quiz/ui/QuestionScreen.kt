package com.example.quiz.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.quiz.ui.components.AnswerOption
import com.example.quiz.ui.components.AnswerState
import com.example.quiz.ui.components.QuestionCard
import com.example.quiz.ui.components.QuizProgress
import com.example.quiz.ui.theme.CorrectGreen
import com.example.quiz.ui.theme.WrongRed

@Composable
fun QuestionScreen(
    state: QuizUiState.InProgress,
    onEvent: (QuizEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        QuizProgress(number = state.number, total = state.total, score = state.score)

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            QuestionCard(text = state.question.text)

            Spacer(modifier = Modifier.height(8.dp))

            state.question.options.forEachIndexed { index, option ->
                AnswerOption(
                    text = option,
                    letter = 'A' + index,
                    state = answerStateFor(index, state),
                    enabled = !state.isAnswerChecked,
                    onClick = { onEvent(QuizEvent.SelectAnswer(index)) },
                )
            }

            if (state.isAnswerChecked) {
                AnswerFeedback(
                    isCorrect = state.isAnswerCorrect,
                    correctAnswer = state.question.options[state.question.correctIndex],
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ActionButton(state = state, onEvent = onEvent)
    }
}

@Composable
private fun ActionButton(
    state: QuizUiState.InProgress,
    onEvent: (QuizEvent) -> Unit,
) {
    val buttonModifier = Modifier
        .fillMaxWidth()
        .height(52.dp)

    if (!state.isAnswerChecked) {
        Button(
            onClick = { onEvent(QuizEvent.CheckAnswer) },
            enabled = state.selectedIndex != null,
            modifier = buttonModifier,
        ) {
            Text("Проверить", style = MaterialTheme.typography.labelLarge)
        }
    } else {
        Button(
            onClick = { onEvent(QuizEvent.NextQuestion) },
            modifier = buttonModifier,
        ) {
            val label = if (state.isLastQuestion) "Показать результат" else "Следующий вопрос"
            Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun AnswerFeedback(isCorrect: Boolean, correctAnswer: String) {
    Text(
        text = if (isCorrect) "Верно!" else "Неверно. Правильный ответ: $correctAnswer",
        style = MaterialTheme.typography.titleMedium,
        color = if (isCorrect) CorrectGreen else WrongRed,
        modifier = Modifier.padding(top = 4.dp),
    )
}

private fun answerStateFor(index: Int, state: QuizUiState.InProgress): AnswerState = when {
    !state.isAnswerChecked && index == state.selectedIndex -> AnswerState.Selected
    !state.isAnswerChecked -> AnswerState.Default
    index == state.question.correctIndex -> AnswerState.Correct
    index == state.selectedIndex -> AnswerState.Wrong
    else -> AnswerState.Default
}
