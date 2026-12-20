# Дипломный проект: UI-автотесты приложения «Мобильный хоспис»

Проект: **FMHAndroid**, пакет `ru.edu.qamid`.
Автотесты: **Java**, Espresso (JUnit 4), Page Objects + Steps, отчёт **Allure**.
Тесты лежат в `app/src/androidTest/java/ru/edu/qamid/tests/`.

## Как запустить автотесты

1. Склонировать репозиторий:
   ```
   git clone https://github.com/SammasQA/Diplom_Qa_ru.netology.git
   ```
2. Открыть проект в **Android Studio** и дождаться окончания Gradle Sync.
3. Запустить эмулятор **Pixel 4, API 36** (`Device Manager` → ▶) или подключить телефон с Android API 36.
   Проверить, что устройство видно: `adb devices`.
4. Установить в системных настройках эмулятора **английский язык** основным.
   > Язык важен: часть проверок ищет английские тексты — кнопки диалога `OK` / `Cancel`
   > и заголовок `Love is all`. На русской локали кнопки станут «ОК» / «Отмена»,
   > и тесты TC-07, TC-26, TC-27, TC-29, TC-33, TC-34, TC-36 упадут.
5. Открыть папку `app/src/androidTest/java/ru/edu/qamid/tests`.
6. Запустить тесты одним из способов:
   - правой кнопкой мыши по папке `tests` → **Run 'All Tests'**;
   - или в терминале в корне проекта:
     ```
     ./gradlew connectedDebugAndroidTest \
       -Pandroid.testInstrumentationRunnerArguments.testLogin=login2 \
       -Pandroid.testInstrumentationRunnerArguments.testPassword=password2
     ```
   > Логин и пароль передаются instrumentation-аргументами и **обязательны**:
   > без `testPassword` тесты падают с ошибкой
   > `Instrumentation argument testPassword is missing or empty`.

7. Для запуска отдельных тестов: открыть класс (`AuthTest.java`) или метод и нажать ▶ рядом с именем.

## Формирование отчёта Allure

Результаты прогона тесты пишут на устройство в `/data/data/ru.edu.qamid/files/allure-results`.

1. Открыть **Device File Explorer** в Android Studio.
2. Выгрузить каталог `/data/data/ru.edu.qamid/files/allure-results` на компьютер.
3. В терминале в каталоге с выгруженными результатами выполнить:
   ```
   allure serve allure-results
   ```
4. Дождаться генерации отчёта и посмотреть его в открывшемся окне браузера.

Для этого на компьютере должен быть установлен **Allure CLI**.

## Что проверяют тесты

| Класс | Тест-кейсы |
|---|---|
| `AuthTest` | TC-01 … TC-04 |
| `MainTest` | TC-05, 06, 07, 09, 10 |
| `NewsTest` | TC-11, 15, 18, 19, 20 |
| `ControlPanelTest` | TC-21 … TC-27, TC-36 |
| `CreateEditTest` | TC-28 … TC-32, TC-37, TC-38, TC-39, TC-40 |
| `OurMissionTest` | TC-33, TC-34 |

Всего **33 теста**. В прогоне: **31 passed**, **1 failed**, **1 skipped**.

- **TC-40** («Создание новости с несуществующей категорией») падает намеренно — он выявляет
  дефект приложения. Баг оформлен как
  [issue #1](https://github.com/SammasQA/Diplom_Qa_ru.netology/issues/1); после исправления
  тест должен пройти. Подробности — в `Result.md`.
- **TC-11** («Отображение пустого списка новостей») помечен `@Ignore`: тест зависит от данных
  общего бэкенда, а на сервере всегда есть видимые новости. Причина описана в `Result.md`.

## Требования к окружению

- Android Studio с Android SDK, эмулятор или телефон **API 36**;
- системный язык устройства — английский;
- доступ в сеть: приложение работает с бэкендом
  `https://students.netoservices.ru/qamid-diplom-backend/`;
- учётные данные администратора: `login2` / `password2`;
- Allure CLI для просмотра отчёта.
