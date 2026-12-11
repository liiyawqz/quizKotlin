package com.example.quiz.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quiz.data.QuestionRepository
import com.example.quiz.ui.theme.QuizTheme


@Composable
fun QuizScreen(
    modifier: Modifier = Modifier,
    viewModel: QuizViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    QuizContent(state = state, onEvent = viewModel::onEvent, modifier = modifier)
}

@Composable
fun QuizContent(
    state: QuizUiState,
    onEvent: (QuizEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state) {
        QuizUiState.Start -> StartScreen(
            questionCount = QuestionRepository.questions.size,
            onStart = { onEvent(QuizEvent.StartQuiz) },
            modifier = modifier,
        )

        is QuizUiState.InProgress -> QuestionScreen(
            state = state,
            onEvent = onEvent,
            modifier = modifier,
        )

        is QuizUiState.Result -> ResultScreen(
            score = state.score,
            total = state.total,
            onRestart = { onEvent(QuizEvent.Restart) },
            modifier = modifier,
        )
    }
}


@Preview(name = "Старт", showBackground = true)
@Composable
private fun StartPreview() {
    QuizTheme { QuizContent(state = QuizUiState.Start, onEvent = {}) }
}

@Preview(name = "Вопрос: выбран ответ", showBackground = true)
@Composable
private fun QuestionSelectedPreview() {
    QuizTheme {
        QuizContent(
            state = QuizUiState.InProgress(
                question = QuestionRepository.questions[1],
                number = 2,
                total = QuestionRepository.questions.size,
                selectedIndex = 2,
                score = 1,
            ),
            onEvent = {},
        )
    }
}

@Preview(name = "Вопрос: ошибка", showBackground = true)
@Composable
private fun QuestionWrongPreview() {
    QuizTheme {
        QuizContent(
            state = QuizUiState.InProgress(
                question = QuestionRepository.questions[3],
                number = 4,
                total = QuestionRepository.questions.size,
                selectedIndex = 1,
                isAnswerChecked = true,
                score = 3,
            ),
            onEvent = {},
        )
    }
}

@Preview(name = "Результат", showBackground = true)
@Composable
private fun ResultPreview() {
    QuizTheme { QuizContent(state = QuizUiState.Result(score = 8, total = 10), onEvent = {}) }
}
