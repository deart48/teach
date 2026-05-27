# Education Management

Простое CRUD-приложение для учёта преподавателей и курсов.

Эволюция проекта (этапы из задания):

1. Структура + in-memory + консоль (SOLID).
2. Слой JDBC + SQLite, переключение на БД без изменения остального кода.
3. Замена консоли на сервлеты, запуск на Tomcat. **Текущий этап.**

## Стек

- Java 21
- Сервлет-API 4.0 (`javax.servlet`)
- JSTL 1.2 (старый, на `javax`)
- SQLite-JDBC
- Встроенный Apache Tomcat 9 — нужен только для запуска через `Main`. Само
  приложение в рантайме использует **только** сервлет-API и JSTL.

## Структура

```
src/main/java/ru/vsu
├── Main.java                 — поднимает встроенный Tomcat
├── factory/                  — фабрики моделей и приложения (не менялось по сути)
├── model/                    — Teacher, Course, Identifiable (не менялось)
├── repository/               — Repository<T>, InMemory* и jdbc/* (не менялось)
├── service/EducationService  — бизнес-логика (не менялось)
├── ui/ConsoleUI              — старый консольный UI, оставлен как было
└── web/                      — новый веб-слой (сервлеты + ServletContextListener)

src/main/webapp
├── index.jsp                 — редирект на /home
└── WEB-INF
    ├── web.xml
    └── jsp/                  — JSP-страницы, верстаются через JSTL
```

Принцип перехода с консоли на сервлеты: код консоли не трогали, в
`EducationApplicationFactory` добавлен один публичный метод `createService()`,
который переиспользуют и `ConsoleUI`, и сервлеты через
`AppContextListener`.

## Запуск

### 1. Из IntelliJ IDEA (рекомендуется)

1. Открыть `pom.xml` как Maven-проект, Project SDK — Java 21.
2. Запустить `ru.vsu.Main` (правый клик → Run).
3. Открыть `http://localhost:8080/`.

### 2. Из командной строки через Maven

```bash
mvn compile
mvn exec:java
# или, собрав толстый jar:
mvn package
java -jar target/teach-all.jar
```

### 3. Без Maven (если есть локальный репозиторий `~/.m2`)

```bash
javac -d target/classes -cp "$(<классpath>)" $(find src/main/java -name '*.java')
java -cp "target/classes:$(<класспас>)" ru.vsu.Main
```

### Параметры

- `-Dteach.port=8080` — порт.
- `-Dteach.contextPath=""` — context path (по умолчанию корень).
- `-Dteach.jdbc.url=jdbc:sqlite:teach.db` — JDBC-URL базы.

## Маршруты

| URL | Что делает |
|-----|------------|
| `/` или `/home` | Главная |
| `/teachers` | CRUD преподавателей |
| `/courses` | CRUD курсов |
| `/links` | Назначение и снятие курсов с преподавателей |
| `/reports?kind=teachers\|courses\|full` | Отчёты |
