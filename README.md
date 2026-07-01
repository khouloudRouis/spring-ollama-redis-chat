# Spring Ollama Redis Chat (WIP)

A lightweight chat service built with **Spring Boot**, **Spring AI**, and a **local Ollama** model, using **Redis** to persist conversation history.

## Features
- Chat with a locally-running Ollama model (no external API key required)
- Conversation history stored in Redis, keyed by `conversationId`
- History capped to a configurable size to control context length and memory usage
- JSON-based message storage for reliable parsing (no fragile string prefixes)

## Requirements
- Java 17+
- Maven
- [Ollama](https://ollama.ai) running locally with a pulled model (e.g. `ollama pull llama3`)
- Redis (local instance or Docker)

## Getting Started

1. **Start Ollama**
   ```bash
   ollama serve
   ollama pull llama3
   ```

2. **Start Redis**
   ```bash
   docker run -p 6379:6379 redis
   ```

3. **Configure `application.properties`**
   ```properties
   spring.ai.ollama.base-url=http://localhost:11434
   spring.ai.ollama.chat.model=llama3
   spring.data.redis.host=localhost
   spring.data.redis.port=6379
   chat.history.max-size=40
   ```

4. **Run the app**
   ```bash
   mvn spring-boot:run
   ```

## API

**POST** `/chat`
```json
{
  "conversationId": "abc123",
  "question": "What is Spring AI?"
}
```

**Response**
```json
{
  "answer": "Spring AI is..."
}
```

## Project Structure
```
com.khouloud.chat
├── dto/            # ChatResponseDTO, ChatRole
├── service/         # ChatService, RedisService
└── ...
```

## Notes
- Conversation history is trimmed automatically once it exceeds `chat.history.max-size`, to keep prompts within the model's context window.
- Corrupted or unparsable history entries are skipped rather than crashing the request.

## License
MIT
