# Структура проєкту

```
app/src/main/java/com/example/lab4mobiki/
│
├── data/
│   ├── api/
│   │   ├── ApiClient.kt              # Налаштування Retrofit та OkHttp
│   │   └── SpaceXApiService.kt     # Інтерфейс API для отримання кораблів
│   │
│   ├── database/
│   │   ├── AppDatabase.kt            # Room Database
│   │   ├── Converters.kt             # TypeConverters для вкладених об'єктів
│   │   └── ShipDao.kt                 # DAO для роботи з кораблями в БД
│   │
│   ├── model/
│   │   └── Ship.kt                    # Модель даних корабля (Entity для Room)
│   │
│   └── repository/
│       └── ShipRepository.kt         # Репозиторій для роботи з API та БД
│
├── di/
│   └── AppModule.kt                   # Dependency Injection модуль
│
├── navigation/
│   └── NavGraph.kt                   # Навігація між екранами
│
├── ui/
│   ├── screen/
│   │   ├── ShipListScreen.kt          # Екран списку кораблів
│   │   └── ShipDetailScreen.kt       # Екран детальної інформації про корабель
│   │
│   ├── theme/
│   │   ├── Color.kt                   # Кольори теми
│   │   ├── Theme.kt                   # Тема додатку
│   │   └── Type.kt                    # Типографіка
│   │
│   └── viewmodel/
│       ├── ShipListViewModel.kt       # ViewModel для списку кораблів
│       ├── ShipDetailViewModel.kt     # ViewModel для деталей корабля
│       └── ViewModelFactory.kt        # Factory для створення ViewModels
│
└── MainActivity.kt                    # Головна активність додатку
```

## Опис компонентів

### Data Layer
- **api/** - Мережеві запити через Retrofit
- **database/** - Локальна база даних Room
- **model/** - Моделі даних
- **repository/** - Логіка роботи з даними (API + БД)

### UI Layer
- **screen/** - Екрани додатку (Jetpack Compose)
- **viewmodel/** - ViewModels для управління станом
- **theme/** - Тематизація додатку

### Navigation
- **navigation/** - Навігація між екранами

### Dependency Injection
- **di/** - Модуль для ініціалізації залежностей

