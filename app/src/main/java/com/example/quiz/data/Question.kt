package com.example.quiz.data

/**
 * Один вопрос викторины.
 *
 * @param text текст вопроса
 * @param options варианты ответа (3–4 штуки)
 * @param correctIndex индекс правильного варианта в списке [options]
 */
data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int,
)
