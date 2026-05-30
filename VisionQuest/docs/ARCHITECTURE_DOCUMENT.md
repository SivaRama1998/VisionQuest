# VisionQuest - System Architecture Document

**Version:** 1.0  
**Date:** May 30, 2026

## 1. Architecture Overview

VisionQuest follows **Clean Architecture** principles combined with **MVVM** pattern, ensuring testability, maintainability, and scalability.

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                       │
│  (Jetpack Compose UI, ViewModels, Navigation)               │
├─────────────────────────────────────────────────────────────┤
│                    DOMAIN LAYER                              │
│  (Use Cases, Entities, Repository Interfaces)               │
├─────────────────────────────────────────────────────────────┤
│                    DATA LAYER                                │
│  (Repositories, Data Sources, Room, Firebase)               │
├─────────────────────────────────────────────────────────────┤
│              CROSS-CUTTING CONCERNS                          │
│  (DI, Core Utilities, Analytics, Security)                  │
└─────────────────────────────────────────────────────────────┘
```

## 2. Layer Breakdown

### 2.1 Presentation Layer

**Purpose:** Handles UI rendering and user interaction

**Components:**
- `screens/` - Composable screens
- `viewmodels/` - State management
- `navigation/` - Navigation graph
- `theme/` - Material Design 3 theme
- `components/` - Reusable UI components
- `animations/` - Shared animations

**State Management:**
- StateFlow for reactive state
- ViewModel holds UI state
- Single source of truth pattern

### 2.2 Domain Layer

**Purpose:** Business logic, use cases, entity definitions

**Components:**
- `entities/` - Pure data classes (User, GameSession, etc.)
- `repositories/` - Interface definitions (contracts)
- `usecases/` - Business logic encapsulation
- `exception/` - Domain-specific exceptions

**Key Principle:** Independent of frameworks, databases, UI

### 2.3 Data Layer

**Purpose:** Data access and persistence

**Components:**
- `repositories/` - Implementation of domain repository interfaces
- `local/` - Room database (DAO, entities, database)
- `remote/` - Firebase integration
- `datasource/` - Data source abstractions
- `mapper/` - Entity mappers (Room ↔ Domain)

**Data Sources:**
1. **Local (Room Database)** - Offline capability, caching
2. **Remote (Firebase)** - Cloud sync, real-time features

### 2.4 Dependency Injection (Hilt)

**Purpose:** Inversion of Control, loose coupling

**Modules:**
- `DataModule` - Repositories, data sources
- `DomainModule` - Use cases
- `PresentationModule` - ViewModels
- `FirebaseModule` - Firebase clients
- `DatabaseModule` - Room database

**Scope:**
- `@Singleton` - Single instance app-wide
- `@ViewModelScoped` - Per ViewModel lifecycle

## 3. Core Modules

### 3.1 Authentication Module
- Google Sign-In integration
- Firebase Authentication
- Token management
- Session persistence

### 3.2 Game Engine Module
- Base game framework
- Common game mechanics
- Difficulty management
- Score calculation

### 3.3 Analytics Module
- Event tracking
- Firebase Analytics integration
- Crash reporting (Crashlytics)
- Performance monitoring

### 3.4 Notification Module
- WorkManager for scheduling
- Daily/weekly challenges
- Streak reminders
- Push notifications

### 3.5 Offline Support Module
- Room database for local storage
- Sync queue management
- Conflict resolution
- Connectivity detection

## 4. Data Flow Architecture

```
User Interaction
       ↓
    ViewModel
       ↓
    Use Case
       ↓
  Repository (Interface)
       ↓
  ┌─────────────────────┐
  │ Local DB (Room)     │
  │ Remote (Firebase)   │
  │ Hybrid (both)       │
  └─────────────────────┘
       ↓
    Response
       ↓
  ViewModel (State Update)
       ↓
  Compose UI (Recomposition)
```

## 5. Game Architecture

### 5.1 Game Base Framework

```
BaseGame (Abstract)
├── GameViewModel
├── GameEngine
├── ScoreCalculator
├── DifficultyManager
└── GameState

├── ColorDifferenceGame
├── ShapeRecognitionGame
├── VisualMemoryGame
├── PeripheralVisionGame
├── FocusSwitchGame
├── MotionTrackingGame
├── ReactionSpeedGame
├── ContrastDetectionGame
├── NumberSearchGame
└── LetterVisionGame
```

### 5.2 Game States

```
Sealed class GameState {
    object Loading
    data class Ready(val gameData: GameData)
    data class Playing(val currentRound: Int, val score: Int)
    data class Paused(val currentRound: Int)
    data class GameOver(val finalScore: Int, val accuracy: Double)
    data class Error(val message: String)
}
```

## 6. Database Schema

### Room Entities

```
UserEntity
├── uid: String (Primary Key)
├── name: String
├── email: String
├── avatarUrl: String
├── visionScore: Int
├── currentLevel: Int
├── totalPlayTime: Long
├── xpPoints: Int
├── lastLogin: Long

GameSessionEntity
├── sessionId: String (Primary Key)
├── userId: String (Foreign Key)
├── gameType: String
├── difficulty: String
├── score: Int
├── accuracy: Double
├── duration: Long
├── date: Long
├── mistakes: Int
├── reactionTime: Int

AchievementEntity
├── achievementId: String (Primary Key)
├── userId: String (Foreign Key)
├── achievementType: String
├── unlockedDate: Long

DailyChallengeEntity
├── challengeId: String (Primary Key)
├── userId: String (Foreign Key)
├── gameType: String
├── targetScore: Int
├── completed: Boolean
├── date: Long
```

## 7. Firebase Integration

### 7.1 Firestore Collections

```
users/
├── {uid}/
│   ├── profile (name, email, avatar, etc.)
│   ├── stats (visionScore, totalPlayTime, etc.)
│   └── preferences (theme, notifications, etc.)

gameSessions/
├── {sessionId}/
│   ├── userId
│   ├── gameType
│   ├── score
│   ├── accuracy
│   └── timestamp

leaderboards/
├── global/
│   ├── daily
│   ├── weekly
│   └── allTime
└── friends/
    └── {friendId}/rankings

achievements/
├── {achievementId}/
│   ├── title
│   ├── description
│   ├── icon
│   └── unlocked users

dailyChallenges/
├── {date}/
│   └── {challengeId}/
```

### 7.2 Firebase Security Rules

- User can only read/write own data
- Leaderboard read-only for all users
- Achievements append-only
- Real-time sync with offline support

## 8. Authentication Flow

```
User Clicks Sign In
       ↓
Google Sign-In Dialog
       ↓
Receive ID Token
       ↓
Firebase Auth (signInWithCredential)
       ↓
Create/Update User Profile
       ↓
Save Session Token
       ↓
Navigate to Home
       ↓
Restore User State
```

## 9. Game Lifecycle

```
Game Start
   ↓
Initialize GameEngine
   ↓
Load Game Assets & Settings
   ↓
Display Tutorial (if first time)
   ↓
Play Mode
   ├─ Present Challenge
   ├─ Detect User Input
   ├─ Validate Response
   ├─ Calculate Score
   └─ Update UI
   ↓
Game Over
   ↓
Save Session to Database
   ↓
Update User Stats
   ↓
Sync to Firebase
   ↓
Display Results Screen
```

## 10. Synchronization Strategy

### 10.1 Offline-First Approach

1. **Local-First:** All operations written to Room immediately
2. **Background Sync:** Periodic sync of local changes to Firebase
3. **Conflict Resolution:** Server timestamp wins; log conflicts
4. **Connectivity Detection:** WorkManager-based periodic sync

### 10.2 Sync Queue

```
Local Operation
   ↓
Save to Room (immediate)
   ↓
Add to SyncQueue
   ↓
UI Updated (optimistic)
   ↓
Background Sync Service
   ├─ Check Connectivity
   ├─ Push Changes to Firebase
   ├─ Mark as Synced
   └─ Remove from Queue
```

## 11. Error Handling Strategy

```
Try Operation
   ↓
   ├─ Success: Update UI, Sync
   └─ Failure: Categorize Error
       ├─ Network: Queue for retry, show offline message
       ├─ Authentication: Redirect to login
       ├─ Validation: Show user-friendly error
       ├─ Server: Log to Crashlytics, show generic error
       └─ Unknown: Log and retry
```

## 12. Performance Optimization

### 12.1 UI Performance
- Lazy composition of list items
- Memoization of reusable Composables
- Efficient animations (native rendering)
- Suspend animations on background

### 12.2 Network Performance
- Image caching (Coil)
- GraphQL/REST batch queries
- Pagination for large datasets
- Compression for transfers

### 12.3 Database Performance
- Indexed queries
- Selective entity loading
- Connection pooling
- Query optimization

### 12.4 Memory Management
- ViewModel lifecycle aligned with screen lifecycle
- Proper Coroutine cancellation
- Resource cleanup in onCleared()
- Image memory optimization

## 13. Security Architecture

### 13.1 Authentication Security
- Google Sign-In verified tokens
- Firebase Secure Rules enforcement
- Session token encryption
- Automatic token refresh

### 13.2 Data Security
- Room database encryption
- HTTPS for all Firebase communication
- User data isolation (Firestore Rules)
- Sensitive data not logged

### 13.3 Code Security
- Input validation on all user inputs
- SQL injection prevention (Room ORM)
- API key management via Firebase
- No hardcoded credentials

## 14. Testing Architecture

### 14.1 Unit Tests
- ViewModels with fake repositories
- Use cases with test doubles
- Repository implementations
- Score calculation engine

### 14.2 Integration Tests
- Repository + Firebase integration
- Room database operations
- Complete use case chains

### 14.3 UI Tests
- Compose UI component testing
- Screen navigation flows
- User interaction scenarios

### 14.4 Performance Tests
- App launch time
- Memory profiling
- Frame rate monitoring
- Battery consumption

## 15. Deployment Architecture

### 15.1 Build Pipeline

```
Code Commit
   ↓
Lint & Static Analysis
   ↓
Unit Tests
   ↓
Integration Tests
   ↓
Build APK/AAB
   ↓
UI Tests
   ↓
Generate Metrics
   ↓
Release to Play Store (manual approval)
```

### 15.2 Versioning

- **Semantic Versioning:** MAJOR.MINOR.PATCH
- **Build Number:** Auto-incremented per build
- **Firebase Remote Config:** Feature flags

## 16. Monitoring & Analytics

### 16.1 Key Metrics

- Daily Active Users (DAU)
- Monthly Active Users (MAU)
- Session Length
- Game Completion Rate
- Crash Rate
- Frame Drop Rate

### 16.2 Tracking Events

- User onboarding
- Game start/completion
- Achievement unlock
- Purchase events
- Error events

---

**Architecture Reviewed By:**
- Android Architect
- Lead Developer
- QA Lead

**Last Updated:** May 30, 2026
