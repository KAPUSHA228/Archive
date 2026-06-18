# gateway-service

API-шлюз системы АСНИ. Единая точка входа для всего публичного трафика — проксирует запросы к внутренним микросервисам и выполняет JWT-аутентификацию.

## Порт

`8080`

## Запуск

```bash
# Локальный запуск (требует переменную JWT_SECRET)
JWT_SECRET=your-secret ./gradlew bootRun

# Docker Compose (требует внешнюю сеть asni-network)
docker network create asni-network  # если ещё не создана
docker compose up --build
```

## Маршруты

| Публичный путь           | Целевой сервис            | Порт |
|--------------------------|---------------------------|------|
| `/api/v1/auth/**`        | auth-service              | 8081 |
| `/api/v1/users/**`       | auth-service              | 8081 |
| `/api/v1/datasets/**`    | data-storage-service      | 8082 |
| `/api/v1/surveys/**`     | survey-service            | 8083 |
| `/api/v1/analytics/**`   | analytics-service         | 8084 |

## Аутентификация

Все запросы, кроме `POST /api/v1/auth/login`, требуют заголовок:

```
Authorization: Bearer <JWT-токен>
```

При успешной валидации токена в запрос к downstream-сервису добавляются заголовки `X-User-Id` и `X-User-Role`.

## Переменные окружения

| Переменная           | По умолчанию                                     | Описание                  |
|----------------------|--------------------------------------------------|---------------------------|
| `JWT_SECRET`         | `changeme-replace-in-production-256bit-secret-key!!` | Секрет для подписи JWT    |
| `AUTH_SERVICE_URL`   | `http://auth-service:8081`                       | URL auth-service          |
| `STORAGE_SERVICE_URL`| `http://data-storage-service:8082`               | URL data-storage-service  |
| `SURVEY_SERVICE_URL` | `http://survey-service:8083`                     | URL survey-service        |
| `ANALYTICS_SERVICE_URL`| `http://analytics-service:8084`                | URL analytics-service     |
| `SERVER_PORT`        | `8080`                                           | Порт сервера              |
