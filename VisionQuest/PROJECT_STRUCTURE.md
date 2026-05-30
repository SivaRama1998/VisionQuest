# VisionQuest - Android App
## Project Structure

### Root Level
```
VisionQuest/
├── app/                           # Main application module
├── buildSrc/                      # Gradle build scripts
├── docs/                          # Documentation
├── .github/                       # GitHub Actions CI/CD
├── build.gradle                   # Root build config
├── settings.gradle                # Gradle settings
├── gradle.properties              # Gradle properties
├── local.properties               # Local development properties
├── proguard-rules.pro            # Code obfuscation rules
└── google-services.json          # Firebase configuration
```

### App Module Structure
```
app/
├── src/
│   ├── main/
│   │   ├── kotlin/com/visionquest/
│   │   │   ├── MainActivity.kt              # App entry point
│   │   │   ├── VisionQuestApp.kt            # Application class
│   │   │   ├── data/                        # Data layer
│   │   │   ├── domain/                      # Domain layer (business logic)
│   │   │   ├── presentation/                # Presentation layer (UI)
│   │   │   ├── di/                          # Dependency injection
│   │   │   ├── core/                        # Core utilities
│   │   │   ├── games/                       # Game implementations
│   │   │   └── firebase/                    # Firebase integration
│   │   ├── res/
│   │   │   ├── values/                      # String resources
│   │   │   ├── colors.xml                   # Color definitions
│   │   │   └── AndroidManifest.xml          # App manifest
│   │   └── google-services.json             # Firebase config
│   ├── test/kotlin/                         # Unit tests
│   └── androidTest/kotlin/                  # Integration tests
└── build.gradle                             # App build config

```

### Layer Details

#### Data Layer
```
data/
├── local/
│   ├── VisionQuestDatabase.kt              # Room database
│   ├── dao/
│   │   ├── UserDao.kt
│   │   ├── GameSessionDao.kt
│   │   ├── AchievementDao.kt
│   │   └── DailyChallengeDao.kt
│   └── entity/
│       ├── UserEntity.kt
│       ├── GameSessionEntity.kt
│       ├── AchievementEntity.kt
│       └── DailyChallengeEntity.kt
├── remote/
│   ├── FirebaseUserService.kt
│   ├── FirebaseGameService.kt
│   ├── FirebaseLeaderboardService.kt
│   └── FirebaseAnalyticsService.kt
├── repository/
│   ├── AuthRepository.kt
│   ├── UserRepository.kt
│   ├── GameRepository.kt
│   ├── LeaderboardRepository.kt
│   └── AchievementRepository.kt
├── mapper/
│   ├── UserMapper.kt
│   ├── GameSessionMapper.kt
│   └── AchievementMapper.kt
└── datasource/
    ├── UserLocalDataSource.kt
    ├── UserRemoteDataSource.kt
    ├── GameLocalDataSource.kt
    └── GameRemoteDataSource.kt
```

#### Domain Layer
```
domain/
├── entity/
│   ├── User.kt
│   ├── GameSession.kt
│   ├── Achievement.kt
│   ├── DailyChallenge.kt
│   └── GameScore.kt
├── repository/
│   ├── IAuthRepository.kt
│   ├── IUserRepository.kt
│   ├── IGameRepository.kt
│   ├── ILeaderboardRepository.kt
│   └── IAchievementRepository.kt
├── usecase/
│   ├── auth/
│   │   ├── LoginUseCase.kt
│   │   ├── LogoutUseCase.kt
│   │   └── CheckAuthStatusUseCase.kt
│   ├── user/
│   │   ├── GetUserProfileUseCase.kt
│   │   ├── UpdateUserProfileUseCase.kt
│   │   └── GetUserStatsUseCase.kt
│   ├── game/
│   │   ├── StartGameUseCase.kt
│   │   ├── SaveGameSessionUseCase.kt
│   │   ├── GetGameHistoryUseCase.kt
│   │   └── CalculateGameScoreUseCase.kt
│   ├── achievement/
│   │   ├── UnlockAchievementUseCase.kt
│   │   ├── GetUserAchievementsUseCase.kt
│   │   └── CheckAchievementProgressUseCase.kt
│   └── leaderboard/
│       ├── GetGlobalLeaderboardUseCase.kt
│       ├── GetFriendsLeaderboardUseCase.kt
│       └── UpdateLeaderboardUseCase.kt
├── exception/
│   ├── DomainException.kt
│   ├── AuthenticationException.kt
│   ├── NetworkException.kt
│   └── DataException.kt
└── model/
    ├── GameDifficulty.kt
    ├── GameType.kt
    ├── VisionScore.kt
    └── Achievement.kt
```

#### Presentation Layer
```
presentation/
├── screens/
│   ├── splash/
│   │   └── SplashScreen.kt
│   ├── login/
│   │   ├── LoginScreen.kt
│   │   └── LoginViewModel.kt
│   ├── home/
│   │   ├── HomeScreen.kt
│   │   └── HomeViewModel.kt
│   ├── games/
│   │   ├── GameSelectionScreen.kt
│   │   ├── game_1_color_difference/
│   │   │   ├── ColorDifferenceScreen.kt
│   │   │   └── ColorDifferenceViewModel.kt
│   │   ├── game_2_shape_recognition/
│   │   ├── game_3_visual_memory/
│   │   ├── ... (games 4-10)
│   │   └── results/
│   │       ├── GameResultsScreen.kt
│   │       └── GameResultsViewModel.kt
│   ├── analytics/
│   │   ├── AnalyticsScreen.kt
│   │   └── AnalyticsViewModel.kt
│   ├── leaderboard/
│   │   ├── LeaderboardScreen.kt
│   │   └── LeaderboardViewModel.kt
│   ├── history/
│   │   ├── HistoryScreen.kt
│   │   └── HistoryViewModel.kt
│   ├── achievements/
│   │   ├── AchievementsScreen.kt
│   │   └── AchievementsViewModel.kt
│   └── settings/
│       ├── SettingsScreen.kt
│       └── SettingsViewModel.kt
├── navigation/
│   ├── NavGraph.kt
│   ├── NavigationDestination.kt
│   └── NavController.kt
├── component/
│   ├── ActionButton.kt
│   ├── GradientBox.kt
│   ├── StatCard.kt
│   ├── GameCard.kt
│   ├── LeaderboardEntry.kt
│   ├── AchievementBadge.kt
│   ├── ChartComponent.kt
│   └── LoadingIndicator.kt
├── theme/
│   ├── Theme.kt
│   ├── Color.kt
│   ├── Typography.kt
│   └── Shapes.kt
├── animation/
│   ├── SharedAnimations.kt
│   └── TransitionAnimations.kt
└── state/
    ├── UiState.kt
    └── SnackbarManager.kt
```

#### Core Utilities
```
core/
├── util/
│   ├── Logger.kt
│   ├── TimeUtils.kt
│   ├── ValidationUtils.kt
│   ├── DateTimeUtils.kt
│   └── FileUtils.kt
├── extension/
│   ├── ContextExtensions.kt
│   ├── StringExtensions.kt
│   ├── ComposableExtensions.kt
│   └── CoroutineExtensions.kt
├── constant/
│   ├── AppConstants.kt
│   ├── GameConstants.kt
│   ├── FirebaseConstants.kt
│   └── NetworkConstants.kt
├── encryption/
│   ├── EncryptionManager.kt
│   └── SecurePreferences.kt
└── exception/
    ├── ExceptionHandler.kt
    └── ErrorMapper.kt
```

#### Game Implementations
```
games/
├── base/
│   ├── BaseGame.kt                     # Abstract base game class
│   ├── GameEngine.kt                   # Game logic engine
│   ├── ScoreCalculator.kt              # Score computation
│   └── DifficultyManager.kt            # Difficulty scaling
├── game_1_color_difference/
│   ├── ColorDifferenceGame.kt
│   └── ColorDifferenceLogic.kt
├── game_2_shape_recognition/
│   ├── ShapeRecognitionGame.kt
│   └── ShapeRecognitionLogic.kt
├── game_3_visual_memory/
│   ├── VisualMemoryGame.kt
│   └── VisualMemoryLogic.kt
├── game_4_peripheral_vision/
├── game_5_focus_switch/
├── game_6_motion_tracking/
├── game_7_reaction_speed/
├── game_8_contrast_detection/
├── game_9_number_search/
├── game_10_letter_vision/
└── scoring/
    ├── VisionScoreCalculator.kt
    └── ScoreThresholds.kt
```

#### Firebase Integration
```
firebase/
├── auth/
│   ├── FirebaseAuthManager.kt
│   ├── GoogleSignInHelper.kt
│   └── TokenManager.kt
├── firestore/
│   ├── FirestoreCollections.kt
│   ├── UserCollectionHelper.kt
│   ├── GameSessionCollectionHelper.kt
│   ├── LeaderboardCollectionHelper.kt
│   └── AchievementCollectionHelper.kt
├── analytics/
│   ├── AnalyticsLogger.kt
│   ├── EventTracker.kt
│   └── AnalyticsConstants.kt
├── crashlytics/
│   ├── CrashlyticsManager.kt
│   └── ExceptionReporter.kt
└── sync/
    ├── SyncManager.kt
    ├── SyncQueue.kt
    └── ConflictResolver.kt
```

#### Dependency Injection
```
di/
├── AppModule.kt                  # App-level singletons
├── DataModule.kt                 # Data layer DI
├── DomainModule.kt               # Domain layer DI
├── PresentationModule.kt         # Presentation DI
├── FirebaseModule.kt             # Firebase clients
├── DatabaseModule.kt             # Room database
├── AnalyticsModule.kt            # Analytics DI
└── NotificationModule.kt         # Notification DI
```

---

This structure ensures:
- ✅ Clear separation of concerns
- ✅ Testability at each layer
- ✅ Scalability for adding new games
- ✅ Easy maintenance and navigation
- ✅ Follows Clean Architecture principles
- ✅ MVVM pattern compliance
- ✅ Dependency injection organization
