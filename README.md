# Ktor Todo App

A simple Todo application built with Ktor and Kotlin.

## Features

- Basic Ktor server setup with Netty engine
- RESTful API endpoints (to be implemented)
- Clean project structure

## Prerequisites

- Java 24 or higher
- Kotlin 1.9.10 or higher

## Getting Started

### Clone the repository

```bash
git clone https://github.com/SoNiC-HeRE/ktor-todo-app.git
cd ktor-todo-app
```

### Run the application

```bash
./gradlew run
```

The server will start on `http://localhost:8080`

### Test the application

Visit `http://localhost:8080` in your browser to see "Hello, Ktor!" message.

## Project Structure

```
├── app/
│   ├── src/main/kotlin/com/example/
│   │   └── Application.kt          # Main application file
│   └── build.gradle.kts            # App dependencies and configuration
├── gradle/
│   └── libs.versions.toml          # Version catalog
├── settings.gradle.kts             # Project settings
└── README.md                       # This file
```

## Dependencies

- **Ktor Server Core**: Core Ktor server functionality
- **Ktor Server Netty**: Netty-based HTTP server engine
- **Logback Classic**: Logging framework

## Next Steps

- [ ] Add Todo data models
- [ ] Implement CRUD API endpoints
- [ ] Add database persistence
- [ ] Add input validation
- [ ] Add error handling
- [ ] Add tests

## License

This project is open source and available under the [MIT License](LICENSE).
