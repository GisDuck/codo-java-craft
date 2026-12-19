# Настройка JDK 17 и кэша Gradle для codomod в IntelliJ IDEA

Инструкция для Windows. У проекта `codomod` используются Minecraft 1.20.1, Forge 47.2.0, JDK 17 и Gradle Wrapper 8.1.1.

## 1. Подготовь три папки

Перенеси файлы на диск компьютера. Названия у папок могут быть свои.

| Что нужно | Как проверить содержимое |
|---|---|
| **JDK 17** | Открой папку JDK. Внутри неё должны быть `bin\java.exe` и `bin\javac.exe`. Если у тебя ZIP с JDK, сначала распакуй его. |
| **Кэш Gradle** | Выбранная папка должна содержать `caches` и `wrapper`. Проверь `caches\modules-2`, кэш ForgeGradle в `caches` и `wrapper\dists\gradle-8.1.1-bin`. Сохрани остальные файлы внутри перенесённых папок `caches` и `wrapper\dists`. |
| **Проект codomod** | Распакуй `codomod.zip` целиком. В `Finished` должны быть `build.gradle`, `gradlew.bat`, `gradle\wrapper` и `src`. Для готового примера открой `Finished`. Для самостоятельной работы на уроке открой `Starter`. |

Пример. Если файл Gradle лежит по пути `C:\MinecraftMod\GradleCache\wrapper\dists\gradle-8.1.1-bin\…`, в IDEA нужно выбрать `C:\MinecraftMod\GradleCache`. Если после копирования внутри `GradleCache` появилась ещё одна папка `.gradle`, выбирай вложенную `.gradle`, внутри которой лежат `caches` и `wrapper`.

## 2. Выбери Java 17 в IDEA

1. Через **File → Open** открой папку `Finished` или `Starter`, в которой лежит `build.gradle`.
2. Открой **File → Project Structure → Project**.
3. В поле **SDK** выбери **JDK 17**. Если его нет в списке, выбери **Add SDK → JDK** или **Add JDK from disk**. Укажи корень перенесённой папки JDK, например `C:\MinecraftMod\jdk-17`. В выбранной папке должна быть подпапка `bin`.
4. Нажми **Apply → OK**.

## 3. Укажи папку кэша и Java для Gradle

Открой **File → Settings → Build, Execution, Deployment → Build Tools → Gradle**. Быстрый вход в настройки — `Ctrl+Alt+S`.

| Поле в IDEA | Что выбрать |
|---|---|
| **Gradle user home** | Корень перенесённого кэша, например `C:\MinecraftMod\GradleCache`. Внутри этой папки должны лежать `caches` и `wrapper`. |
| **Distribution** | **`gradle-wrapper.properties` file**. В некоторых версиях IDEA этот вариант называется **Gradle Wrapper**. В проекте уже указана версия 8.1.1. |
| **Gradle JVM** | Тот же **JDK 17**, который выбрал в **Project Structure**. |

Нажми **Apply → OK**. Открой окно **Gradle** справа и нажми **Reload All Gradle Projects**. После синхронизации запусти задачу **`runClient`** в этом окне. Для проверки готового проекта дождись главного меню Minecraft, открой мир в творческом режиме и найди рубиновую руду во вкладке **«Строительные блоки»**.

## 4. Если Gradle снова что-то скачивает

- **`Downloading ... gradle-8.1.1-bin.zip`** — проверь **Gradle user home** и всю папку `wrapper\dists\gradle-8.1.1-bin`, включая её вложенную папку с длинным буквенно-цифровым именем. `gradle\wrapper` внутри проекта содержит настройки и загрузчик Gradle.
- **В выводе названы Forge, Minecraft, Maven или имя библиотеки** — Gradle или ForgeGradle обновляет сведения о зависимостях либо загружает недостающие файлы. Сверь путь в **Gradle user home** и содержимое `caches`. В `codomod` версия плагина ForgeGradle задана диапазоном `[6.0,6.2)`, поэтому Gradle может повторно проверять доступные версии.
- **IDEA предлагает скачать JDK** — проверь оба поля, **Project SDK** и **Gradle JVM**. Для каждого укажи уже перенесённый JDK 17 с `bin\javac.exe`.

Если готовый `Finished` доходит до главного меню, текущая связка проекта, Java и Gradle работает. Чтобы точно понять, что докачалось, открой окно **Build** и найди строку `Downloading` с именем файла.

## Справка

- [JetBrains — как добавить JDK из папки](https://www.jetbrains.com/help/idea/sdk.html)
- [JetBrains — настройки Gradle в IntelliJ IDEA](https://www.jetbrains.com/help/idea/gradle-settings.html)
- [Gradle — структура кэша и папок Wrapper](https://docs.gradle.org/current/userguide/directory_layout.html)
