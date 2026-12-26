# Автоматизированное UI-тестирование Wikipedia

Проект содержит набор автоматизированных UI-тестов для проверки базовой функциональности англоязычной версии сайта [Wikipedia](https://wikipedia.org).

## 1. Стек технологий и зависимости

Проект построен на базе **Apache Maven** и использует следующие зависимости (указаны в `pom.xml`):

* **Java (JDK):** версия 17 (`maven.compiler.release = 17`)
* **Selenium WebDriver (`org.seleniumhq.selenium:selenium-java`):** версия `4.27.0` — управление браузером и взаимодействие с элементами страницы
* **TestNG (`org.testng:testng`):** версия `7.10.2` — организация тестов, аннотации (`@Test`, `@BeforeMethod`, `@AfterMethod`) и проверки (`Assert`)
* **Maven Surefire Plugin (`org.apache.maven.plugins:maven-surefire-plugin`):** версия `3.5.6` — запуск тестов через Maven и генерация стандартных отчётов TestNG (`usedefaultlisteners = true`)

### Системные требования для запуска
* Установленная **JDK 17** или выше
* Установленный **Apache Maven 3.6+** (либо встроенный Maven в IntelliJ IDEA)
* Установленный браузер **Google Chrome** (актуальной версии — совместимый ChromeDriver загружается автоматически через встроенный Selenium Manager)
* Доступ в интернет для скачивания Maven-зависимостей и загрузки страниц `https://wikipedia.org`

## 2. Структура проекта и тестовые сценарии

```text
├── pom.xml                                  # Конфигурация сборки и зависимости
└── src/
    └── test/
        └── java/
            ├── BaseTest.java                # Инициализация и закрытие ChromeDriver
            ├── HomepageTest.java            # Проверка элементов главной страницы
            ├── NavigationTest.java          # Проверка переходов по пунктам меню
            ├── SearchTest.java              # Проверка поиска существующей статьи
            ├── SearchNoResultsTest.java     # Проверка поиска по несуществующему запросу
            └── ArticleTest.java             # Проверка заголовка и инфобокса статьи
```

Всего реализовано **6 тестовых методов** в 5 тестовых классах:
1. `HomepageTest#homepageDisplaysCoreElements` — проверка отображения логотипа, строки поиска и ссылки *Contents*.
2. `NavigationTest#clickingContentsOpensContentsPage` — переход в раздел *Wikipedia:Contents*.
3. `NavigationTest#clickingCurrentEventsOpensPortalPage` — переход на портал *Portal:Current events*.
4. `SearchTest#searchForJavaReturnsRelevantArticle` — поиск статьи `"Java (programming language)"` и проверка её заголовка.
5. `SearchNoResultsTest#searchForGibberishShowsNoResultsMessage` — поиск случайного набора символов и проверка сообщения об отсутствии результатов.
6. `ArticleTest#javaArticleDisplaysTitleAndInfobox` — проверка заголовка и инфобокса на странице статьи о Java.

## 3. Инструкция по запуску тестов

### Клонирование репозитория
```bash
git https://github.com/ZakharSudo/auto-tests-finish.git
cd auto-tests-finish
```

### Способ 1: Запуск всех тестов через Maven (основной)
```bash
mvn clean test
```

### Способ 2: Запуск через TestNG XML
Если в проект добавлен файл конфигурации набора тестов `testng.xml` (например, в корень проекта или `src/test/resources/testng.xml`), запуск выполняется командой:
```bash
mvn test -DsuiteXmlFile=testng.xml
```
*(В IntelliJ IDEA также можно нажать правой кнопкой мыши по `testng.xml` или папке `src/test/java` и выбрать **Run**.)*

### Способ 3: Запуск отдельных классов или методов
* Запуск одного тестового класса:
  ```bash
  mvn test -Dtest=SearchTest
  ```
* Запуск нескольких конкретных классов:
  ```bash
  mvn test -Dtest=HomepageTest,NavigationTest
  ```
* Запуск одного конкретного тестового метода:
  ```bash
  mvn test -Dtest=NavigationTest#clickingContentsOpensContentsPage
  ```

## 4. Передаваемые параметры и настройки запуска

### Параметры командной строки Maven / Surefire
* `-Dtest=<ИмяКласса>[#<имяМетода>]` — выборочный запуск классов или отдельных тестов.
* `-DsuiteXmlFile=<путь_к_файлу.xml>` — указание XML-файла TestNG для запуска набора тестов.
* `-Dmaven.test.failure.ignore=true` — продолжать сборку даже при падении отдельных тестов (полезно при генерации полного отчёта).
* `-Dsurefire.rerunFailingTestsCount=1` — автоматический перезапуск упавших тестов указанное число раз.

## 6. Пример отчётов о выполнении тестов

### Вывод в консоли при успешном прохождении (`mvn test`)
```text
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running TestSuite
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 18.42 s -- in TestSuite
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

### Файлы отчётов TestNG и Surefire
После выполнения `mvn test` благодаря настройке `<usedefaultlisteners>true</usedefaultlisteners>` в `pom.xml` автоматически формируются следующие отчёты в папке `target/surefire-reports/`:
* `target/surefire-reports/index.html` — интерактивный HTML-отчёт TestNG со списком всех пройденных/упавших методов, временем выполнения и стектрейсами ошибок (открывается в любом браузере).
* `target/surefire-reports/emailable-report.html` — компактный сводный HTML-отчёт для отправки.
* `target/surefire-reports/testng-results.xml` — структурированный XML-отчёт с результатами каждого теста.
* `target/surefire-reports/TestSuite.txt` — текстовая сводка выполнения набора тестов.
