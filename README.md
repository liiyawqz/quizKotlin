# Викторина (Kotlin + Jetpack Compose)

Лабораторная работа № 6, вариант 4 — «Викторина».

## Как запустить
1. Android Studio → **File → Open** → выбрать папку `QuizApp`.
2. Дождаться синхронизации Gradle (Android Studio сама скачает Gradle 8.9 и зависимости).
3. Запустить конфигурацию `app` на эмуляторе или телефоне (Android 7.0+).

## Структура
```
com.example.quiz
├── MainActivity.kt            — точка входа, тема и Scaffold
├── data/
│   ├── Question.kt            — модель вопроса
│   └── QuestionRepository.kt  — локальный список из 10 вопросов
└── ui/
    ├── QuizUiState.kt         — состояния экрана: Start / InProgress / Result
    ├── QuizEvent.kt           — события (команды) от пользователя
    ├── QuizViewModel.kt       — логика и StateFlow с состоянием
    ├── QuizScreen.kt          — выбор экрана по состоянию + @Preview
    ├── StartScreen.kt         — стартовый экран
    ├── QuestionScreen.kt      — экран вопроса
    ├── ResultScreen.kt        — итоговый экран
    ├── components/            — QuizProgress, QuestionCard, AnswerOption
    └── theme/                 — цвета, шрифты, QuizTheme (Material 3)
```

## Как течёт состояние
UI → `onEvent(QuizEvent)` → `QuizViewModel` меняет `MutableStateFlow` → UI получает новое
`QuizUiState` через `collectAsStateWithLifecycle()` → рекомпозиция.
# quizKotlin
