# News Flow Client App

Android-приложение на Kotlin + Jetpack Compose для просмотра новостей Guardian.

- Лента новостей через `LazyColumn`.
- Экран деталей статьи через Navigation Compose.
- Загрузка новостей через Retrofit и `suspend fun`.
- Состояния экрана: Loading, Success, Error, Empty.
- Категории: Technology, World, Sport, Culture, Business, Science.
- Поиск по кнопке Search.
- Ручное обновление через кнопку Refresh в `TopAppBar`.
- Room-кэш последних успешно загруженных новостей.
- Открытие оригинала статьи через `ACTION_VIEW`.
- Поделиться ссылкой через `ACTION_SEND`.
