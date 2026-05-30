# VisionQuest

## Eye Power Testing & Vision Training Android App

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.10-blue.svg)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-10+-green.svg)](https://www.android.com)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-1.5.4-purple.svg)](https://developer.android.com/jetpack/compose)

---

## 📱 About

VisionQuest is a comprehensive Android application that gamifies vision and eye health assessment. It combines scientifically-designed eye tests with engaging game mechanics to provide users with:

- **10 Unique Vision Games** - Comprehensive visual skill testing
- **Vision Scoring System** - 0-1000 scale with detailed breakdowns
- **Progress Tracking** - Monitor improvements over time
- **Achievements & Badges** - Gamified progression system
- **Global Leaderboards** - Compete with players worldwide
- **Offline Support** - Play anywhere, sync when online
- **Dark/Light Themes** - Beautiful, accessible UI
- **Firebase Integration** - Cloud sync and real-time features

---

## 🎮 Game List

1. **Color Difference Detection** - Distinguish subtle color variations
2. **Shape Recognition** - Identify odd shapes
3. **Visual Memory Challenge** - Recall patterns
4. **Peripheral Vision Test** - Detect edge objects
5. **Focus Switch Challenge** - Rapid focus transitions
6. **Motion Tracking** - Track moving targets
7. **Reaction Speed Test** - Quick reflexes
8. **Contrast Detection** - Low-contrast visibility
9. **Number Search** - Find target numbers
10. **Letter Vision Test** - Visual acuity measurement

---

## 🛠️ Tech Stack

### Architecture & Patterns
- **Clean Architecture** - Layered, testable design
- **MVVM Pattern** - ViewModel-driven state management
- **Repository Pattern** - Data abstraction
- **Dependency Injection** - Hilt DI container

### Core Technologies
- **Language:** Kotlin 1.9.10
- **UI Framework:** Jetpack Compose 1.5.4
- **Design System:** Material Design 3
- **Database:** Room ORM
- **Async:** Coroutines + StateFlow
- **Networking:** Firebase + OkHttp

### Firebase Services
- **Authentication:** Google Sign-In + Firebase Auth
- **Database:** Firestore + Realtime Database
- **Analytics:** Firebase Analytics
- **Crash Reporting:** Crashlytics
- **Remote Config:** Feature flags

### Testing
- **Unit Tests:** JUnit 4 + Mockk
- **Integration:** Room Testing + Firebase Emulator
- **UI Testing:** Compose Testing Framework
- **Code Coverage:** JaCoCo (Target: 90%+)

---

## 📋 Requirements

- **Android SDK:** API 29+ (Android 10+)
- **JDK:** Java 17+
- **Gradle:** 8.1.0+
- **RAM:** 4GB minimum
- **Storage:** 250MB free space

---

## 🚀 Quick Start

### 1. Clone Repository

```bash
git clone https://github.com/visionquest/visionquest-android.git
cd VisionQuest
```

### 2. Setup Android SDK

```bash
# Set ANDROID_HOME in your environment
export ANDROID_HOME=/path/to/android/sdk

# Or update local.properties
echo "sdk.dir=/path/to/android/sdk" > local.properties
```

### 3. Configure Firebase

```bash
# Download google-services.json from Firebase Console
# Place in: app/google-services.json

# Update Firebase project ID in:
# - build.gradle (buildConfigField)
# - local.properties
```

### 4. Setup Google Sign-In

```bash
# Get SHA-1 fingerprint
./gradlew signingReport

# Add to Google Cloud Console OAuth credentials
# Add web client credentials to build.gradle
```

### 5. Build & Run

```bash
# Build debug APK
./gradlew assembleDebug

# Run on connected device/emulator
./gradlew installDebug
./gradlew app:run

# Or use Android Studio Run configuration
```

---

## 📁 Project Structure

```
VisionQuest/
├── app/                                    # Main application module
│   ├── src/main/
│   │   ├── kotlin/com/visionquest/
│   │   │   ├── data/                      # Data layer (Room, Firebase, Repositories)
│   │   │   ├── domain/                    # Domain layer (Entities, Repositories, UseCases)
│   │   │   ├── presentation/              # UI layer (Screens, ViewModels, Theme)
│   │   │   ├── di/                        # Dependency injection modules
│   │   │   ├── core/                      # Utilities, Constants, Extensions
│   │   │   ├── games/                     # Game implementations
│   │   │   ├── firebase/                  # Firebase integration
│   │   │   ├── MainActivity.kt
│   │   │   └── VisionQuestApp.kt
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   ├── src/test/                          # Unit tests
│   ├── src/androidTest/                   # Integration & UI tests
│   └── build.gradle                       # App-level build config
├── docs/                                  # Documentation
│   ├── ARCHITECTURE_DOCUMENT.md
│   ├── PRODUCT_REQUIREMENTS_DOCUMENT.md
│   ├── DEPLOYMENT_GUIDE.md
│   ├── TESTING_GUIDE.md
│   └── USER_GUIDE.md
├── .github/workflows/                     # CI/CD pipelines
│   └── ci-cd.yml
├── build.gradle                           # Root build config
├── settings.gradle                        # Gradle settings
├── gradle.properties                      # Gradle properties
├── local.properties                       # Local dev config
├── proguard-rules.pro                     # ProGuard rules
└── README.md                              # This file
```

---

## 🧪 Testing

### Run All Tests

```bash
# Unit tests
./gradlew test

# Integration tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Both
./gradlew test connectedAndroidTest

# With coverage report
./gradlew test jacocoTestReport
```

### Run Specific Tests

```bash
# Single test class
./gradlew test --tests UserRepositoryTest

# Pattern matching
./gradlew test --tests "*Scoring*"

# Single method
./gradlew test --tests UserRepositoryTest.testGetUserProfile_Success
```

### View Coverage Report

```bash
# Generate JaCoCo report
./gradlew jacocoTestReport

# Open HTML report
open app/build/reports/jacoco/test/html/index.html
```

---

## 📊 Build & Deploy

### Debug Build

```bash
./gradlew assembleDebug
```

### Release Build

```bash
# Requires signing configuration
./gradlew assembleRelease

# Or build App Bundle for Play Store
./gradlew bundleRelease
```

### CI/CD Pipeline

Automated testing and deployment via GitHub Actions:

```yaml
# .github/workflows/ci-cd.yml
- Lint & Static Analysis
- Unit Tests
- Integration Tests
- Build APK/AAB
- SonarQube Analysis
- Deploy to Play Store (main branch only)
```

---

## 📖 Documentation

- **[Architecture Document](docs/ARCHITECTURE_DOCUMENT.md)** - System design and layer breakdown
- **[Product Requirements](docs/PRODUCT_REQUIREMENTS_DOCUMENT.md)** - Feature specifications
- **[Deployment Guide](docs/DEPLOYMENT_GUIDE.md)** - Build and release instructions
- **[Testing Guide](docs/TESTING_GUIDE.md)** - Test strategy and execution
- **[User Guide](docs/USER_GUIDE.md)** - End-user documentation

---

## 🔧 Development Setup

### Prerequisites

1. **Android Studio Giraffe or later**
2. **JDK 17+**
3. **Android SDK API 34** (with build tools 34.0.0)

### Environment Setup

```bash
# Clone the repository
git clone <repo_url>
cd VisionQuest

# Update gradle.properties if needed
echo "org.gradle.jvmargs=-Xmx4096m" >> gradle.properties

# Sync Gradle
./gradlew sync

# Download dependencies
./gradlew build -x assembleRelease
```

### Configuration Files

**local.properties** (local development):
```properties
sdk.dir=/path/to/android/sdk
```

**gradle.properties** (gradle configuration):
```properties
org.gradle.jvmargs=-Xmx4096m
android.useAndroidX=true
```

---

## 🔐 Security

### Security Features

- ✅ Firebase Security Rules for data access
- ✅ Google Sign-In authentication
- ✅ Token encryption and refresh
- ✅ Data encryption in transit (HTTPS)
- ✅ Local data encryption (Room)
- ✅ Input validation on all user inputs
- ✅ Secure storage for sensitive data
- ✅ Crashlytics error monitoring

### Privacy

- All user data is private (Firebase Rules)
- No third-party data sharing
- Compliance with GDPR & CCPA
- User can delete account and data anytime
- See [Privacy Policy](https://visionquest.app/privacy)

---

## 🐛 Troubleshooting

### Build Issues

**Error: "google-services.json not found"**
```bash
# Download from Firebase Console
# Place in app/ directory
cp ~/Downloads/google-services.json app/
```

**Error: "Gradle daemon heap space error"**
```bash
# Increase heap size in gradle.properties
echo "org.gradle.jvmargs=-Xmx4096m" >> gradle.properties
```

### Runtime Issues

**Google Sign-In fails**
- Verify SHA-1 fingerprint in Google Cloud Console
- Check OAuth consent screen configuration
- Ensure google-services.json is updated

**Firebase connection errors**
- Check Firestore rules (should allow authenticated access)
- Verify network connectivity
- Check Firebase project ID in build.gradle

### Test Failures

**Flaky tests**
- Run with `--info` flag for details
- Check for timing dependencies
- Increase timeout values for slow devices

---

## 🤝 Contributing

### Contribution Guidelines

1. Fork the repository
2. Create feature branch: `git checkout -b feature/new-feature`
3. Commit changes: `git commit -m 'Add new feature'`
4. Push to branch: `git push origin feature/new-feature`
5. Open Pull Request

### Code Standards

- Follow Kotlin conventions
- 90%+ test coverage required
- All tests must pass
- Code review approval required
- Merge to main requires CI/CD success

---

## 📝 License

This project is licensed under the MIT License - see [LICENSE](LICENSE) file for details.

---

## 👥 Team

**VisionQuest Development Team**
- Product Manager
- UI/UX Designer
- Android Architect
- Kotlin Developer
- Game Developer
- Backend Engineer
- QA Engineer
- Security Engineer
- DevOps Engineer

---

## 📞 Support

- **Email:** support@visionquest.app
- **Website:** https://visionquest.app
- **Issues:** GitHub Issues
- **Discussions:** GitHub Discussions

---

## 🎯 Roadmap

### v1.0 (Current)
- ✅ 10 vision games
- ✅ User authentication
- ✅ Progress tracking
- ✅ Achievements
- ✅ Leaderboards

### v1.1 (Planned)
- [ ] AR-based eye tests
- [ ] Multiplayer challenges
- [ ] AI difficulty tuning
- [ ] Integration with health apps

### v2.0 (Future)
- [ ] Real-time multiplayer
- [ ] Coach messaging
- [ ] Healthcare provider integration
- [ ] Wearable support

---

**Made with ❤️ for better vision**

---

Last Updated: May 30, 2026
