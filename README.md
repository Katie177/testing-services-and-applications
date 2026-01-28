# Автоматизированное тестирование веб- и мобильного приложения

Данный проект реализует автоматизированные тесты для веб-сайта woman.ru и Android-приложения Wikipedia с использованием Java, Selenium, Appium и TestNG.

## Стек технологий
- Язык: Java 11+
- Сборка: Maven
- Фреймворки: 
  - Веб-тесты: Selenium WebDriver, TestNG, WebDriverManager
  - Мобильные тесты: Appium Java Client, TestNG
- Архитектура: Page Object Model

## Установка и настройка

### Предварительные требования
1. Установленный JDK 11 или выше
2. Apache Maven
3. Appium Server (можно установить через npm: `npm install -g appium`)
4. Android SDK и эмулятор (или подключенное реальное устройство)
5. Установленное приложение Wikipedia на устройстве/эмуляторе

### Зависимости
Зависимости указаны в `pom.xml`. Для их установки выполните:
```bash
mvn clean install
```

## Запуск тестов

### Веб-тесты
Для запуска веб-тестов используйте команду:
```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```
или напрямую через TestNG:
```bash
mvn test
```

Веб-тесты выполняются на сайте woman.ru и включают следующие сценарии:
- Проверка загрузки главной страницы
- Навигация по разделам (Красота, Мода, Здоровье и др.)
- Поиск по ключевым запросам (макияж, уход за кожей и др.)
- Проверка перехода к статьям с результатов поиска
- Проверка отображения контента и структуры страниц
- Тестирование формы поиска с различными запросами
- Проверка URL-паттернов для разных разделов

### Мобильные тесты
Перед запуском убедитесь, что:
- Appium Server запущен (`appium`)
- Android-устройство подключено или эмулятор запущен
- Приложение Wikipedia установлено

Запуск мобильных тестов:
```bash
mvn test -Dsurefire.suiteXmlFiles=testng_mobile.xml
```

Мобильные тесты выполняются для приложения Wikipedia и включают следующие сценарии:
1. Поиск статьи по ключевому слову и проверка корректности страницы
2. Проверка заголовка открытой статьи
3. Прокрутка статьи и переход к определенным разделам
4. Смена языковых настроек и проверка работы поиска на выбранном языке
5. Навигация между страницами (возврат на главный экран)

## Структура проекта
```
src/
├── test/
│   ├── java/
│   │   ├── com/
│   │   │   ├── woman/
│   │   │   │   └── tests/
│   │   │   │       ├── BaseTest.java
│   │   │   │       ├── NavigationTests.java
│   │   │   │       ├── ContentTests.java
│   │   │   │       ├── SearchTests.java
│   │   │   │       ├── FormTests.java
│   │   │   │       └── ... 
│   │   │   └── wikipedia/
│   │   │       └── tests/
│   │   │           ├── MobileBaseTest.java
│   │   │           ├── MobileSearchTests.java
│   │   │           ├── MobileArticleTests.java
│   │   │           ├── MobileLanguageTests.java
│   │   │           └── ...
│   │   └── resources/
│   │       ├── test.properties
│   │       └── mobile.properties
├── pom.xml
├── testng.xml
├── testng_mobile.xml
└── README.md
```

## Конфигурация
Параметры конфигурации разделены на два файла:

### Веб-тесты (`src/test/resources/test.properties`)
- `baseUrl=https://woman.ru` — базовый URL тестируемого сайта

### Мобильные тесты (`src/test/resources/mobile.properties`)
- `appium.server.url` — адрес запущенного Appium сервера
- `platform.name`, `platform.version`, `device.name` — параметры устройства
- `app.package`, `app.activity` — идентификаторы приложения Wikipedia
- `implicit.wait.timeout` — таймауты ожидания элементов

## Особенности реализации
- Реализован подход, аналогичный Page Object Model, с вынесением логики взаимодействия с элементами в тестовые классы
- Конфигурация тестов вынесена в properties-файлы (test.properties и mobile.properties)
- Использованы аннотации TestNG (@BeforeMethod, @AfterMethod, @Test)
- Реализованы явные ожидания и стабильные локаторы
- Для веб-тестов используется WebDriverManager для автоматической загрузки драйверов
- Для мобильных тестов используется Appium с UiAutomator2
- Веб-тесты используют ChromeDriver с настроенными опциями для стабильной работы
- Мобильные тесты используют AndroidDriver с полной конфигурацией через capabilities

## Отчеты
После выполнения тестов отчеты генерируются в папку `test-output/` в формате HTML и XML.

## Рекомендации по запуску
1. Убедитесь, что Appium Server запущен перед выполнением мобильных тестов
2. Проверьте подключение устройства командой `adb devices`
3. При необходимости обновите конфигурацию в `mobile.properties` (версия Android, имя устройства)
4. Для веб-тестов драйверы браузеров устанавливаются автоматически через WebDriverManager
5. Запуск веб-тестов: `mvn test`
6. Запуск мобильных тестов: `mvn test -Dsurefire.suiteXmlFiles=testng_mobile.xml`

## Примеры команд запуска

### Запуск всех веб-тестов
```bash
mvn test
```

### Запуск всех мобильных тестов
```bash
mvn test -Dsurefire.suiteXmlFiles=testng_mobile.xml
```

### Запуск конкретного теста
```bash
mvn test -Dtest=NavigationTests
```

## Конфигурация для CI

Пример GitHub Actions workflow (`.github/workflows/test.yml`):
```yaml
name: Run Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v2
    
    - name: Set up JDK 11
      uses: actions/setup-java@v2
      with:
        java-version: '11'
        distribution: 'temurin'
    
    - name: Set up Node.js
      uses: actions/setup-node@v2
      with:
        node-version: '16'
    
    - name: Install Appium
      run: npm install -g appium
    
    - name: Start Appium Server
      run: appium &
      env:
        JAVA_HOME: /opt/java/openjdk
    
    - name: Wait for Appium
      run: |
        sleep 10
        curl http://127.0.0.1:4723/wd/hub/status || exit 1
    
    - name: Set up Android Emulator
      uses: reactivecircus/android-emulator-runner@v2
      with:
        api-level: 30
        script: mvn test -Dsurefire.suiteXmlFiles=testng_mobile.xml
    
    - name: Run Web Tests
      run: mvn test
```