# VisionQuest - Development Setup Guide

Complete step-by-step instructions to set up the VisionQuest project for development.

## Prerequisites

### Required Software

- **Android Studio**: Giraffe (2022.3.1) or later
- **JDK**: Java Development Kit 17 or later
- **Android SDK**: API 34 (Build Tools 34.0.0)
- **Git**: For version control
- **Gradle**: 8.1.0 or later (bundled with Android Studio)

### System Requirements

- **OS**: Windows 10+, macOS 11+, or Linux
- **RAM**: 8GB minimum (16GB recommended)
- **Storage**: 50GB free space (Android SDK + emulator + project)
- **Processor**: Multi-core processor

## Installation Steps

### 1. Install Android Studio

**Windows/macOS/Linux:**
1. Download from [Android Studio Official](https://developer.android.com/studio)
2. Run installer and follow setup wizard
3. Install Android SDK during setup
4. Install emulator (recommended)

### 2. Install Java 17

**Windows (Chocolatey):**
```bash
choco install openjdk17
```

**macOS (Homebrew):**
```bash
brew install openjdk@17
export JAVA_HOME=/usr/local/opt/openjdk@17
```

**Linux (apt):**
```bash
sudo apt-get install openjdk-17-jdk
```

### 3. Clone Repository

```bash
git clone https://github.com/visionquest/visionquest-android.git
cd VisionQuest
```

### 4. Configure Android SDK

**Option A: Android Studio GUI**
1. Open Android Studio
2. Tools → SDK Manager
3. Ensure "API 34" is installed
4. Install "Android SDK Build-Tools 34.0.0"

**Option B: Command Line**
```bash
# List installed SDKs
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --list

# Install API 34
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager "platforms;android-34"
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager "build-tools;34.0.0"
```

### 5. Configure Environment Variables

**Windows:**
```batch
setx ANDROID_HOME %APPDATA%\Android\Sdk
setx JAVA_HOME "C:\Program Files\Java\jdk-17"
setx PATH %PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\emulator
```

**macOS/Linux:**
```bash
export ANDROID_HOME=$HOME/Android/Sdk
export JAVA_HOME=/usr/libexec/java_home -v 17
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator
```

### 6. Setup Project

```bash
# Navigate to project
cd VisionQuest

# Create local.properties
echo "sdk.dir=$ANDROID_HOME" > local.properties

# Verify Gradle wrapper
./gradlew --version
```

### 7. Configure Firebase

```bash
# 1. Create Firebase project at https://console.firebase.google.com
# 2. Add Android app with package name: com.visionquest
# 3. Download google-services.json
# 4. Place in app/google-services.json

cp ~/Downloads/google-services.json app/
```

### 8. Configure Google Sign-In

```bash
# 1. Get SHA-1 fingerprint
./gradlew signingReport

# 2. Add to Google Cloud Console OAuth credentials
# 3. Add SHA-1 to Android app configuration in Firebase Console
```

### 9. Build Project

```bash
# Clean build
./gradlew clean

# Download dependencies
./gradlew build

# This may take 5-10 minutes on first run
```

### 10. Run App

**On Emulator:**
```bash
# List available emulators
emulator -list-avds

# Start emulator
emulator -avd Pixel_API_34

# Wait for emulator to boot, then:
./gradlew installDebug
```

**On Physical Device:**
```bash
# Enable USB debugging on device
# Connect via USB

# List connected devices
adb devices

# Install app
./gradlew installDebug
```

## Verification

### Verify Installation

```bash
# Check Java version
java -version

# Check Gradle version
./gradlew --version

# Check Android SDK
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --list_installed

# Check Android tools
adb version
emulator -version
```

### First Run Verification

```bash
# Compile project
./gradlew compileDebugKotlin

# Run unit tests
./gradlew test

# Build debug APK
./gradlew assembleDebug

# Check APK size
ls -lh app/build/outputs/apk/debug/app-debug.apk
```

## Development Workflow

### Opening Project in Android Studio

1. **Open Android Studio**
2. **File → Open**
3. **Select VisionQuest directory**
4. **Wait for Gradle sync to complete**

### Making Changes

```bash
# Create feature branch
git checkout -b feature/new-feature

# Make your changes
# Edit Kotlin files as needed

# Run tests
./gradlew test

# Check lint
./gradlew lint

# Commit changes
git add .
git commit -m "Description of changes"

# Push to GitHub
git push origin feature/new-feature
```

### Running Tests

```bash
# Unit tests
./gradlew test

# Specific test class
./gradlew test --tests UserRepositoryTest

# With coverage
./gradlew test jacocoTestReport

# View report
open app/build/reports/jacoco/test/html/index.html
```

## Common Issues & Solutions

### Issue: "Android SDK not found"

**Solution:**
```bash
# Set ANDROID_HOME
export ANDROID_HOME=/path/to/android/sdk

# Verify
echo $ANDROID_HOME
```

### Issue: "Gradle sync failed"

**Solution:**
```bash
# Clean Gradle cache
./gradlew clean

# Refresh dependencies
./gradlew --refresh-dependencies

# Sync again
./gradlew sync
```

### Issue: "Emulator crashes"

**Solution:**
```bash
# Delete emulator and recreate
emulator -list-avds
emulator -delete-avd Pixel_API_34

# Create new one in Android Studio:
# Tools → AVD Manager → Create Virtual Device
```

### Issue: "Google Sign-In not working"

**Solution:**
1. Run `./gradlew signingReport` to get SHA-1
2. Add to Google Cloud Console
3. Update OAuth consent screen
4. Clear app data: `adb shell pm clear com.visionquest`
5. Reinstall app

### Issue: "Firebase connection errors"

**Solution:**
1. Verify google-services.json exists in app/
2. Check Firestore rules allow authenticated access
3. Enable Firestore in Firebase Console
4. Check network connectivity
5. Clear app cache: `adb shell pm clear com.visionquest`

## IDE Configuration

### Android Studio Settings

**Code Style:**
1. File → Settings → Editor → Code Style
2. Choose "Kotlin"
3. Enable "Optimize imports"

**Inspection:**
1. File → Settings → Editor → Inspections
2. Enable "Kotlin"
3. Enable "Lint"

**Plugins:**
1. File → Settings → Plugins
2. Install "Kotlin"
3. Install "Gradle"

### Keyboard Shortcuts

| Action | Windows/Linux | macOS |
|--------|---------------|-------|
| Build | Ctrl+F9 | Cmd+F9 |
| Run | Shift+F10 | Ctrl+R |
| Debug | Shift+F9 | Ctrl+D |
| Format | Ctrl+Alt+L | Cmd+Alt+L |
| Find | Ctrl+F | Cmd+F |

## Performance Tips

### Gradle Performance

```bash
# Enable parallel builds
echo "org.gradle.parallel=true" >> gradle.properties

# Enable build cache
echo "org.gradle.caching=true" >> gradle.properties

# Increase heap size
echo "org.gradle.jvmargs=-Xmx4096m" >> gradle.properties
```

### Emulator Performance

```bash
# Use hardware acceleration
# Tools → AVD Manager → Edit device → Advanced Settings
# GPU Emulation: Auto
# VM Heap: 2048
```

## Next Steps

1. **Read Documentation:**
   - [Architecture Document](docs/ARCHITECTURE_DOCUMENT.md)
   - [Testing Guide](docs/TESTING_GUIDE.md)
   - [Project Structure](PROJECT_STRUCTURE.md)

2. **Explore Code:**
   - Start with MainActivity.kt
   - Review domain layer entities
   - Check game implementations

3. **Run Tests:**
   - Execute full test suite
   - Review code coverage
   - Check lint reports

4. **Make Changes:**
   - Create feature branch
   - Make improvements
   - Submit pull request

## Support

**Questions?**
- Check [README.md](README.md)
- Review [docs/](docs/) folder
- Check GitHub Issues

**Need Help?**
- Email: dev@visionquest.app
- GitHub Discussions: [Project Discussions](https://github.com/visionquest/visionquest-android/discussions)

---

**Happy Coding! 👨‍💻👩‍💻**

Last Updated: May 30, 2026
