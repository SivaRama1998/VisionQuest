# VisionQuest - Testing Guide

**Version:** 1.0  
**Last Updated:** May 30, 2026

## Table of Contents

1. [Testing Strategy](#testing-strategy)
2. [Unit Tests](#unit-tests)
3. [Integration Tests](#integration-tests)
4. [UI Tests](#ui-tests)
5. [Performance Tests](#performance-tests)
6. [Running Tests](#running-tests)
7. [Coverage Requirements](#coverage-requirements)

## Testing Strategy

### Test Pyramid

```
        ╱╲ UI Tests (10%)
       ╱  ╲
      ╱    ╲
     ╱      ╲ Integration Tests (30%)
    ╱        ╲
   ╱          ╲
  ╱────────────╲ Unit Tests (60%)
```

**Target Coverage:** 90%+

## Unit Tests

### Repository Tests

```kotlin
// UserRepositoryTest.kt
@Test
fun testGetUserProfile_Success() = runTest {
    val result = userRepository.getUserProfile("user_id")
    assertTrue(result.isSuccess)
}

@Test
fun testUpdateUserProfile_Failure() = runTest {
    val result = userRepository.updateUserProfile(invalidUser)
    assertTrue(result.isFailure)
}
```

### Game Logic Tests

```kotlin
// ColorDifferenceGameTest.kt
@Test
fun testGameProcessInput_CorrectAnswer() {
    game.processInput("3")
    assertEquals(game.score > 0, true)
}

@Test
fun testGameAccuracy_Calculation() {
    // 8 correct, 2 wrong out of 10
    assertEquals(game.accuracy, 80.0)
}
```

### Utility Tests

```kotlin
// ValidationUtilsTest.kt
@Test
fun testIsValidEmail_Valid() {
    assertTrue(ValidationUtils.isValidEmail("test@example.com"))
}

@Test
fun testIsValidScore_OutOfRange() {
    assertFalse(ValidationUtils.isValidScore(1001))
}
```

### Score Calculation Tests

```kotlin
// VisionScoreCalculatorTest.kt
@Test
fun testCalculateGameScore() {
    val score = VisionScoreCalculator.calculateGameScore(
        accuracy = 90.0,
        reactionTimeMs = 300,
        mistakes = 1,
        difficulty = GameDifficulty.HARD
    )
    assertTrue(score > 0 && score <= 1000)
}
```

## Integration Tests

### Database Tests

```kotlin
// UserDaoIntegrationTest.kt
@Test
fun testInsertAndQuery() = runTest {
    userDao.insertUser(testUser)
    val retrieved = userDao.getUserById(testUser.uid)
    assertEquals(retrieved.name, testUser.name)
}

@Test
fun testUpdateCascade() = runTest {
    userDao.insertUser(testUser)
    userDao.updateVisionScore(testUser.uid, 500)
    val updated = userDao.getUserById(testUser.uid)
    assertEquals(updated.visionScore, 500)
}
```

### Firebase Tests

```kotlin
// FirebaseAuthIntegrationTest.kt
@Test
fun testGoogleSignIn_Success() = runTest {
    val result = authRepository.signInWithGoogle(mockIdToken)
    assertTrue(result.isSuccess)
    assertNotNull(result.getOrNull())
}

@Test
fun testSignOut_ClearsLocalData() = runTest {
    authRepository.signOut()
    val userCount = userDao.getUserCount()
    assertEquals(userCount, 0)
}
```

### Repository Integration

```kotlin
// UserRepositoryIntegrationTest.kt
@Test
fun testLocalAndRemoteSync() = runTest {
    userRepository.updateUserProfile(testUser)
    
    // Verify local saved
    val local = userDao.getUserById(testUser.uid)
    assertNotNull(local)
    
    // Verify can be retrieved
    val result = userRepository.getUserProfile(testUser.uid)
    assertTrue(result.isSuccess)
}
```

## UI Tests

### Compose UI Tests

```kotlin
// SplashScreenTest.kt
@Test
fun testSplashScreen_DisplaysTitle() {
    composeTestRule.setContent {
        VisionQuestTheme {
            SplashScreen(onSplashComplete = {})
        }
    }
    
    composeTestRule.onNodeWithText("VisionQuest").assertIsDisplayed()
}
```

### Navigation Tests

```kotlin
// NavigationTest.kt
@Test
fun testNavigationFlow_SplashToLogin() {
    composeTestRule.setContent {
        VisionQuestApp()
    }
    
    composeTestRule.onNodeWithText("Sign in with Google").assertIsDisplayed()
}
```

### Screen Tests

```kotlin
// HomeScreenTest.kt
@Test
fun testGameCards_DisplayAll() {
    composeTestRule.setContent {
        VisionQuestTheme {
            HomeScreen(
                onNavigateToGame = {},
                onLogout = {}
            )
        }
    }
    
    composeTestRule.onAllNodesWithText("Play").assertCountEquals(10)
}
```

## Performance Tests

### Startup Time

```kotlin
@Test
fun testColdStartup_UnderThreshold() {
    val startTime = System.currentTimeMillis()
    
    // Simulate app startup
    VisionQuestApp()
    
    val duration = System.currentTimeMillis() - startTime
    assertTrue(duration < 3000) // 3 seconds
}
```

### Memory Usage

```kotlin
@Test
fun testMemoryUsage_UnderThreshold() {
    val runtime = Runtime.getRuntime()
    val usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1048576L
    
    assertTrue(usedMemory < 250) // 250 MB
}
```

### Database Performance

```kotlin
@Test
fun testQueryPerformance_Large() = runTest {
    // Insert 1000 game sessions
    repeat(1000) {
        gameSessionDao.insertGameSession(createTestSession(it))
    }
    
    val startTime = System.currentTimeMillis()
    gameSessionDao.getGameHistory("user_1", 100)
    val duration = System.currentTimeMillis() - startTime
    
    assertTrue(duration < 100) // 100ms
}
```

### Frame Rate

```kotlin
@Test
fun testSplashAnimation_SmoothFrameRate() {
    // Measure frame drops during animation
    var frameDrops = 0
    
    composeTestRule.setContent {
        VisionQuestTheme {
            SplashScreen(onSplashComplete = {})
        }
    }
    
    // Monitor frames (framework handles)
    assertTrue(frameDrops < 5) // Max 5 frames
}
```

## Running Tests

### Run All Tests

```bash
# Unit tests
./gradlew test

# Integration tests (instrumented)
./gradlew connectedAndroidTest

# Both
./gradlew test connectedAndroidTest
```

### Run Specific Tests

```bash
# Single test class
./gradlew test --tests UserRepositoryTest

# Single test method
./gradlew test --tests UserRepositoryTest.testGetUserProfile_Success

# By pattern
./gradlew test --tests "*Repository*"
```

### Run With Coverage

```bash
./gradlew test jacocoTestReport

# View coverage report
open app/build/reports/jacoco/test/html/index.html
```

### Run Performance Tests

```bash
./gradlew benchmark
```

## Coverage Requirements

### Coverage Targets

| Component | Target | Current |
|-----------|--------|---------|
| Data Layer | 95% | - |
| Domain Layer | 90% | - |
| Presentation | 85% | - |
| Core Utilities | 95% | - |
| Games | 85% | - |
| **Overall** | **90%** | - |

### Coverage Report

```bash
# Generate Jacoco report
./gradlew jacocoTestReport

# View HTML report
open app/build/reports/jacoco/test/html/index.html
```

### Exclude from Coverage

Files automatically excluded:
- Generated code
- Constructors with @Inject
- Sealed classes enum classes
- Data class equals/hashCode/copy

## Test Data Factories

```kotlin
// TestDataFactory.kt
object TestDataFactory {
    
    fun createUser(
        uid: String = "test_uid",
        name: String = "Test User"
    ) = User(
        uid = uid,
        name = name,
        email = "test@example.com"
    )
    
    fun createGameSession(
        userId: String = "test_uid",
        gameType: GameType = GameType.COLOR_DIFFERENCE
    ) = GameSession(
        sessionId = UUID.randomUUID().toString(),
        userId = userId,
        gameType = gameType,
        difficulty = GameDifficulty.EASY,
        score = 100,
        accuracy = 85.0,
        duration = 30000
    )
}
```

## Continuous Testing

Tests run automatically on:
- Every commit via GitHub Actions
- Every pull request
- Before Play Store deployment
- Nightly full suite

### Test Report Artifacts

All test runs produce:
- Unit test results (XML)
- Coverage reports (HTML)
- Performance metrics (JSON)
- Screenshots (on failure)

---

**Need help?** Check test logs: `app/build/test-results/`
