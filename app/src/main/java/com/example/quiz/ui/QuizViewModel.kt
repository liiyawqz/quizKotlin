package com.example.quiz.ui

import androidx.lifecycle.ViewModel
import com.example.quiz.data.Question
import com.example.quiz.data.QuestionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class QuizViewModel(
    private val questions: List<Question> = QuestionRepository.questions,
) : ViewModel() {

    private val _uiState = MutableStateFlow<QuizUiState>(QuizUiState.Start)
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun onEvent(event: QuizEvent) {
        when (event) {
            QuizEvent.StartQuiz -> startQuiz()
            is QuizEvent.SelectAnswer -> selectAnswer(event.index)
            QuizEvent.CheckAnswer -> checkAnswer()
            QuizEvent.NextQuestion -> nextQuestion()
            QuizEvent.Restart -> startQuiz()
        }
    }

    private fun startQuiz() {
        _uiState.value = questionState(index = 0, score = 0)
    }

    private fun selectAnswer(index: Int) {
        val state = currentQuestionState() ?: return
        // После проверки ответ менять нельзя
        if (state.isAnswerChecked) return
        _uiState.value = state.copy(selectedIndex = index)
    }

    private fun checkAnswer() {
        val state = currentQuestionState() ?: return
        if (state.selectedIndex == null || state.isAnswerChecked) return

        val newScore = if (state.isAnswerCorrect) state.score + 1 else state.score
        _uiState.value = state.copy(isAnswerChecked = true, score = newScore)
    }

    private fun nextQuestion() {
        val state = currentQuestionState() ?: return
        if (!state.isAnswerChecked) return

        _uiState.value = if (state.isLastQuestion) {
            QuizUiState.Result(score = state.score, total = questions.size)
        } else {
            questionState(index = state.number, score = state.score)
        }
    }

    private fun currentQuestionState(): QuizUiState.InProgress? =
        _uiState.value as? QuizUiState.InProgress

    private fun questionState(index: Int, score: Int) = QuizUiState.InProgress(
        question = questions[index],
        number = index + 1,
        total = questions.size,
        score = score,
    )
}
