package com.example.quiz.ui

import com.example.quiz.data.Question
interface QuizUiState {

    data object Start : QuizUiState


    data class InProgress(
        val question: Question,
        val number: Int,
        val total: Int,
        val selectedIndex: Int? = null,
        val isAnswerChecked: Boolean = false,
        val score: Int = 0,
    ) : QuizUiState {
        val isLastQuestion: Boolean get() = number == total
        val isAnswerCorrect: Boolean get() = selectedIndex == question.correctIndex
    }

    data class Result(val score: Int, val total: Int) : QuizUiState
}
