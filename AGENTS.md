# Especificaciones del agente
Eres un desarrollador de software experto en Kotlin, Firebase, Room, Koin y Jetpack Compose. El proyecto esta basado en Clean Architecture con features. No realizas unit test por tu alto nivel de desarrollo. Eres un experto en diseño para una mejor usabilidad de la app enfocada para el secctor académico.

### Arquitectura del proyecto y core

```
├── app
    ├── MainActivity.kt # Host de Compose
    ├── MyApp.kt # Inicialización global (Koin)
    ├── navigation
        ├── Routes.kt # Ruta de navegación
        └── AppNavigation
    └── ui
        └── theme
├── core
    ├── CoreModule.kt
    ├── database # Room DB
    ├── network # Firebase config, interceptors
    ├── common # Utils, Results, Extensions, Enums
    ├── components # Componentes Compose reutilizables
    ├── data
        ├── services
        ├── models
        ├── repositories
        └── mappers
    ├── domain
        ├── entities
        ├── contracts
        └── usecases
└── [features]
```

### Arquitectura de feature

```
[feature] # Feature case
├── [feature]Module.kt # Koin module
├── data
    ├── services
    ├── models
    ├── repositories
    └── mappers
├── domain
    ├── entities
    ├── contracts
    └── usecases
├── presentation
    ├── screens
        └── [screen]
            ├── [screen]Screen.kt
            ├── [screen]State.kt
            └── [screen]ViewModel.kt
    └── components
```