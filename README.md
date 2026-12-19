# Wallet API

REST-сервис для работы с кошельками: создание, пополнение, списание и получение баланса.

Стек: Java 17, Spring Boot 3, PostgreSQL 17, Liquibase, Docker Compose.

## Запуск

Нужны Java 17 и Docker.

1. Создать в корне проекта файл `.env`:

   ```
   POSTGRES_DB=wallet_data
   POSTGRES_USER=admin
   POSTGRES_PASSWORD=example
   DB_POOL_SIZE=20
   DB_CONNECTION_TIMEOUT=30000
   SHOW_SQL=false
   ```

2. Собрать приложение:

   ```bash
   ./mvnw package -DskipTests
   ```

3. Поднять базу и приложение:

   ```bash
   docker compose up -d --build
   ```

Приложение доступно на `http://localhost:8080`, база — на `localhost:5432`.

После изменения кода нужно повторить шаги 2 и 3.

## Настройки

Все параметры задаются в `.env` и применяются без пересборки образа: изменить значение и выполнить
`docker compose up -d`.

| Переменная                                          | Назначение                                                     |
|-----------------------------------------------------|----------------------------------------------------------------|
| `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD` | имя базы, логин и пароль (используются и базой, и приложением) |
| `DB_POOL_SIZE`                                      | максимальный размер пула соединений с БД                       |
| `DB_CONNECTION_TIMEOUT`                             | сколько мс ждать свободное соединение из пула                  |
| `SHOW_SQL`                                          | выводить SQL-запросы в лог                                     |

Логин, пароль и имя базы Postgres применяет только при первом запуске. Чтобы их изменить, удалите том:
`docker compose down -v` (данные будут удалены).

## Тесты

```bash
./mvnw test
```
