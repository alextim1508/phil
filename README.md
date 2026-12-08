# phil

Проект использует Java 25, Gradle, Spring Boot и Spring AI.

## Запуск

Для запуска нужны Java 25 и доступ к серверу Ollama, на котором установлена выбранная модель.
Чтобы собрать JAR из исходников, выполни в корне проекта `.\gradlew.bat build` в Windows
или `bash ./gradlew build` в Linux. Готовый файл появится в `build/libs/phil.jar`.

С настройками по умолчанию достаточно выполнить `java -jar build/libs/phil.jar`.
Если у тебя уже есть готовый JAR, открой терминал в папке с ним и запусти `java -jar phil.jar`.

| Переменная среды | Что задаёт | По умолчанию |
|---|---|---|
| `OLLAMA_BASE_URL` | Адрес сервера Ollama | `http://localhost:11434` |
| `OLLAMA_MODEL` | Имя модели с тегом | `qwen3.5:4b` |
| `OLLAMA_NUM_CTX` | Размер окна контекста в токенах | `16384` |

Каждую переменную можно задать отдельно. Например, так запускают модель `qwen3:8b` с окном 8192 токена из папки с JAR.

**Windows (cmd)**

```cmd
set "OLLAMA_BASE_URL=http://localhost:11434"
set "OLLAMA_MODEL=qwen3:8b"
set "OLLAMA_NUM_CTX=8192"
java -jar phil.jar
```

**Linux (Bash)**

```bash
OLLAMA_BASE_URL=http://localhost:11434 \
OLLAMA_MODEL=qwen3:8b \
OLLAMA_NUM_CTX=8192 \
java -jar phil.jar
```

Если Ollama запущена на другом компьютере, укажи в `OLLAMA_BASE_URL` его доступный по сети IP-адрес или имя, например `http://192.168.1.10:11434`. Список моделей на этом сервере можно проверить командой `curl http://192.168.1.10:11434/api/tags`, подставив свой адрес.
