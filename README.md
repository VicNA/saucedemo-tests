# saucedemo-tests

Автоматизированные UI-тесты для проверки сценариев авторизации на сайте  
https://www.saucedemo.com/

Проект реализован на Java с использованием Selenium WebDriver и JUnit 5, с применением паттерна Page Object Model (POM).

## 🛠 Используемые технологии

- Java 21
- Maven
- Selenium WebDriver
- JUnit 5
- Allure Reports (через Maven plugin, без установки Allure CLI)
- SLF4J + Logback (логирование)
- Page Object Model (POM)

## ▶️ Запуск тестов

### 1. Убедитесь, что установлены:
- Java 21 или выше
- Maven
- Google Chrome (или другой браузер, если настроен)

```shell
mvn clean test
```

## Запуск и просмотр отчёта

```shell
mvn allure:serve
```
