## 🏗️ Architecture

This project follows **Clean Architecture** with the **MVVM (Model-View-ViewModel)** design pattern. The architecture separates the application into distinct layers, making the codebase easier to understand, maintain, test, and scale.

Although this is a **single-module Android application**, the code is organized into packages that represent the different layers of Clean Architecture.

## 📂 Project Structure

```text
app/
└── src/main/java/
    ├── data/
    │   ├── remote/
    │   ├── repository/
    │   ├── model/
    │   └── mapper/
    │
    ├── domain/
    │   ├── model/
    │   ├── repository/
    │   └── usecase/
    │
    ├── presentation/
    │   ├── screen/
    │   ├── viewmodel/
    │   ├── state/
    │   └── components/
    │
    ├── di/
    └── utils/
```

## 📂 Layer Responsibilities

### 🎨 Presentation Layer

Responsible for displaying data and handling user interactions.

- Jetpack Compose UI
- ViewModels
- UI State & Events
- Navigation
- Reusable UI Components

The Presentation layer communicates only with the Domain layer.

---

### ⚙️ Domain Layer

Contains the core business logic of the application.

- Use Cases
- Repository Interfaces
- Domain Models
- Business Rules

The Domain layer is independent of Android framework classes and data sources.

---

### 🌐 Data Layer

Responsible for fetching and managing application data.

- Repository Implementations
- Retrofit API Services
- DTOs
- Model Mappers
- Remote Data Sources
- Error Handling

The Data layer implements the repository interfaces defined in the Domain layer.

---

### 💉 Dependency Injection

Dependency Injection is implemented using **Hilt**.

Hilt manages:

- ViewModels
- Repository instances
- Retrofit services
- Network dependencies
- Singleton objects

---

## 🔄 Data Flow

```text
Jetpack Compose UI
        │
        ▼
ViewModel
        │
        ▼
Use Case
        │
        ▼
Repository Interface
        │
        ▼
Repository Implementation
        │
        ▼
Retrofit API
        │
        ▼
DTO
        │
        ▼
Mapper
        │
        ▼
Domain Model
        │
        ▼
ViewModel updates UI State
        │
        ▼
Jetpack Compose recomposes
```

## ✨ Benefits

- Clean separation of concerns
- Easy to maintain and extend
- Improved testability
- Scalable project structure
- Independent business logic
- Reusable components
- Better code readability

## 🛠️ Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Clean Architecture
- Hilt
- Retrofit
- Kotlin Coroutines
- Flow / StateFlow
- Navigation Compose
- Gson or Kotlinx Serialization *(depending on your project)*