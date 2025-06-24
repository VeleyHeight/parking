# Микросервис управления парковкой
## Описание
Микросервис для регистрации автомобилей на парковке, обработки выезда и генерации отчетов по парковке за указанный период.
## Исходное задание

Полное описание задачи доступно в файле:  
[Описание задания_Java.md](Описание задания_Java.md)
## Технологии
- Java 17
- Spring Boot 3
- Hibernate
- PostgreSQL
- MapStruct
- Liquibase
- JUnit 5
## Запуск приложения
1. Запустите PostgreSQL (порт 5432)
2. Создайте БД: `CREATE DATABASE parking;`
3. Настройте подключение в `application.yml`:
```yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/parking
    username: postgres
    password: postgres
  jpa:
    hibernate.ddl-auto: validate
```
4. Запустите приложение (порт 8090): 
```bash
./mvnw spring-boot:run
```
## API-эндпоинты:
### 1. Регистрация автомобилей на парковке
### POST ```/api/v1/parking/entry```
Пример запроса: 
```json
{
  "number": "А123АА",
  "carType": "CAR"
}
```
Пример ответа:
```json
{
  "time_in": "2025-06-24T09:31:29.035371Z"
}
```
Статусы:
- Возвращает статус 201 Created: при успешной регистрации.
- Возвращает статус 409 Conflict: если автомобиль уже существует на парковке.
### 2. Выезд автомобиля с парковки
### POST ```/api/v1/parking/exit```
Пример тела запроса: 
```json
{
  "number": "А123АА"
}
```
Пример ответа:
```json
{
  "time_out": "2025-06-24T09:32:18.791772700Z"
}
```
Статусы:
- Возвращает статус 200 OK: при успешной обработке выезда с парковки.
- Возвращает статус 404 Not Found: если автомобиль не найден на парковке.
### 3. Отчетность о парковке
### GET ```/api/v1/parking/report?start_date=2025-06-01&end_date=2025-06-02```
Пример ответа:
```json
{
  "entriesCount": 2,
  "exitsCount": 2,
  "averageParkingDuration": "PT30M20S"
}
```
Статусы:
- Возвращает статус 200 OK: при успешном формировании отчета.
## Unit-тесты
Запуск тестов:
```bash
./mvnw test
```
## Миграции БД
Схема БД управляется через Liquibase
## Структура проекта
```
parking-service/
├── src/
│ ├── main/
│ │ ├── java/org/example/parking/
│ │ │ ├── controller/ # REST контроллеры
│ │ │ ├── dto/ # Data Transfer Objects
│ │ │ ├── models/ # Сущности
│ │ │ │ └── enums/ # Перечисления
│ │ │ ├── mapper/ # MapStruct мапперы
│ │ │ │ └── utils/ # Вспомогательные классы для мапперов
│ │ │ ├── repository/ # Spring Data репозитории
│ │ │ ├── service/ # Бизнес-логика
│ │ │ │ └── impl/ # Реализация бизнес логики
│ │ ├── resources/
│ │ │ ├── db/ # Liquibase миграции
│ │ │ └── application.yml # Конфигурация
│ ├── test/ # Тесты
├── Описание_задания_Java.md # Исходное задание
└── pom.xml # Конфигурация Maven
```
