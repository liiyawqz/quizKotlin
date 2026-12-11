package com.example.quiz.ui
sealed interface QuizEvent {
    data object StartQuiz : QuizEvent
    data class SelectAnswer(val index: Int) : QuizEvent
    data object CheckAnswer : QuizEvent
    data object NextQuestion : QuizEvent
    data object Restart : QuizEvent
}
