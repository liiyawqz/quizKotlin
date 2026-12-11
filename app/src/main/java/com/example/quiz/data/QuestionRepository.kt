package com.example.quiz.data

/**
 * Источник вопросов. По заданию вопросы хранятся в локальном Kotlin-списке.
 */
object QuestionRepository {

    val questions: List<Question> = listOf(
        Question(
            text = "Каким ключевым словом в Kotlin объявляют неизменяемую переменную?",
            options = listOf("var", "val", "let", "def"),
            correctIndex = 1,
        ),
        Question(
            text = "Какой контейнер Compose располагает элементы вертикально?",
            options = listOf("Row", "Box", "Column", "Spacer"),
            correctIndex = 2,
        ),
        Question(
            text = "Какой контейнер позволяет накладывать элементы друг на друга?",
            options = listOf("Box", "Row", "Column", "LazyColumn"),
            correctIndex = 0,
        ),
        Question(
            text = "В каких единицах принято задавать размер текста?",
            options = listOf("px", "dp", "sp", "pt"),
            correctIndex = 2,
        ),
        Question(
            text = "Какой аннотацией помечают функцию, описывающую интерфейс в Compose?",
            options = listOf("@Preview", "@Composable", "@UiThread", "@Inject"),
            correctIndex = 1,
        ),
        Question(
            text = "Какой класс хранит состояние экрана и переживает поворот устройства?",
            options = listOf("Activity", "Intent", "ViewModel", "Modifier"),
            correctIndex = 2,
        ),
        Question(
            text = "Что такое StateFlow?",
            options = listOf(
                "Поток, который всегда хранит текущее значение",
                "Локальная база данных",
                "Контейнер для разметки",
            ),
            correctIndex = 0,
        ),
        Question(
            text = "Как называется повторный вызов composable-функций при изменении состояния?",
            options = listOf("Компиляция", "Рекомпозиция", "Инфляция", "Сериализация"),
            correctIndex = 1,
        ),
        Question(
            text = "Какой оператор безопасно вызывает метод у переменной, которая может быть null?",
            options = listOf("!!", "?.", "::", "->"),
            correctIndex = 1,
        ),
        Question(
            text = "Какая функция сохраняет значение между рекомпозициями?",
            options = listOf("remember", "launch", "lazy", "apply"),
            correctIndex = 0,
        ),
    )
}
