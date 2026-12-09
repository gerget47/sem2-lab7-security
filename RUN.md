# Лабораторная работа 7

Выполнил Игорь Гергет

## Запуск

Из папки проекта с JDK 21 и запущенным Docker

```powershell
docker compose up -d
$env:JWT_SECRET = [Convert]::ToBase64String([Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
.\mvnw.cmd spring-boot:run
```

Для создания первого администратора перед запуском задайте `ADMIN_EMAIL` и `ADMIN_PASSWORD` в окружении

Регистрация и вход доступны через `POST /auth/register` и `POST /auth/login`

Для закрытых запросов передавайте полученный токен в заголовке `Authorization: Bearer <token>`

## Тесты

```powershell
.\mvnw.cmd test
```

Testcontainers использует Docker для запуска PostgreSQL
