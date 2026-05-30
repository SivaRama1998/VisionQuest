# VisionQuest - Deployment Guide

**Version:** 1.0  
**Last Updated:** May 30, 2026

## Table of Contents

1. [Pre-Deployment Checklist](#pre-deployment-checklist)
2. [Build Configuration](#build-configuration)
3. [Firebase Setup](#firebase-setup)
4. [Google Sign-In Configuration](#google-sign-in-configuration)
5. [Play Store Deployment](#play-store-deployment)
6. [Post-Deployment](#post-deployment)
7. [Troubleshooting](#troubleshooting)

## Pre-Deployment Checklist

- [ ] All unit tests passing
- [ ] All integration tests passing
- [ ] Code coverage > 90%
- [ ] No lint warnings
- [ ] Performance tests passing
- [ ] Security review completed
- [ ] Privacy policy updated
- [ ] Terms of service updated
- [ ] Version number updated
- [ ] Release notes prepared

## Build Configuration

### Step 1: Generate Signing Key

```bash
keytool -genkey -v -keystore visionquest.keystore \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -alias visionquest_key
```

### Step 2: Configure Build.gradle

```gradle
signingConfigs {
    release {
        storeFile file("path/to/visionquest.keystore")
        storePassword System.getenv("KEYSTORE_PASSWORD")
        keyAlias System.getenv("KEY_ALIAS")
        keyPassword System.getenv("KEY_PASSWORD")
    }
}

buildTypes {
    release {
        signingConfig signingConfigs.release
        minifyEnabled true
        shrinkResources true
    }
}
```

### Step 3: Build Release APK and AAB

```bash
# Build Release APK
./gradlew assembleRelease

# Build App Bundle (recommended for Play Store)
./gradlew bundleRelease
```

## Firebase Setup

### Step 1: Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create new project: "VisionQuest"
3. Enable Google Analytics

### Step 2: Register Android App

1. In Firebase Console, add Android app
2. Package name: `com.visionquest`
3. Download `google-services.json`
4. Place in `app/` directory

### Step 3: Enable Services

```
☑ Authentication (Google Sign-In)
☑ Firestore Database
☑ Realtime Database
☑ Cloud Analytics
☑ Crashlytics
☑ Remote Config
```

### Step 4: Configure Firestore Rules

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Users can only read/write their own data
    match /users/{userId} {
      allow read, write: if request.auth.uid == userId;
    }
    
    // Game sessions - users can write their own
    match /gameSessions/{sessionId} {
      allow write: if request.auth.uid == request.resource.data.userId;
      allow read: if request.auth.uid == resource.data.userId;
    }
    
    // Leaderboard - public read, admin write
    match /leaderboards/{document=**} {
      allow read: if true;
      allow write: if request.auth.token.admin == true;
    }
    
    // Achievements - users own, admin can write
    match /achievements/{achievementId} {
      allow read, write: if request.auth.uid == resource.data.userId;
    }
  }
}
```

### Step 5: Setup Authentication

1. Go to Authentication → Sign-in method
2. Enable Google Sign-In
3. Add OAuth consent screen
4. Configure authorized domains

## Google Sign-In Configuration

### Step 1: Get SHA-1 Fingerprint

```bash
./gradlew signingReport
```

### Step 2: Configure OAuth

1. Go to [Google Cloud Console](https://console.cloud.google.com)
2. Create OAuth 2.0 credentials
3. Add SHA-1 fingerprint
4. Download credentials JSON

### Step 3: Update AndroidManifest.xml

The manifest is pre-configured with required permissions.

## Play Store Deployment

### Step 1: Create Play Store Account

- Register at [Google Play Console](https://play.google.com/console)
- Complete merchant profile setup
- Add payment method

### Step 2: Create App Listing

1. Click "Create app"
2. Enter app name: "VisionQuest"
3. Default language: English
4. App type: Games
5. Category: Casual/Puzzle

### Step 3: Complete Store Listing

- **Title:** VisionQuest
- **Short Description:** Test and improve your vision through engaging games
- **Full Description:** Complete description with all features
- **Screenshots:** Upload 4-8 screenshots
- **Feature Graphic:** 1024x500px
- **Icon:** 512x512px
- **Privacy Policy:** Set privacy policy URL

### Step 4: Upload APK/AAB

1. Go to Testing → Internal Testing
2. Upload `app-release.aab`
3. Add testers and test for 48+ hours
4. Move to Closed Testing track
5. After review, move to Production

### Step 5: Configure Release Notes

```
Version 1.0.0 - Initial Release

Features:
- 10 vision testing games
- Vision score tracking
- Achievements and badges
- Leaderboard rankings
- Progress analytics
- Offline support
- Dark/Light themes

Bug Fixes:
- Initial release
```

## Post-Deployment

### Step 1: Monitor Metrics

- Check Crashlytics for errors
- Monitor Analytics for usage patterns
- Track Play Store ratings

### Step 2: Set Up Alerts

Create alerts for:
- Crash rate > 0.1%
- ANR rate > 0.05%
- Negative feedback surge
- Performance degradation

### Step 3: Create Support Channel

- Set up support email: support@visionquest.app
- Create FAQ page
- Set up community forum

## Troubleshooting

### Build Failures

**Problem:** `com.google.gms:google-services` not found
```bash
Solution: Run ./gradlew dependencies --refresh-dependencies
```

**Problem:** Gradle daemon heap space error
```bash
Solution: Add to gradle.properties:
org.gradle.jvmargs=-Xmx4096m
```

### Firebase Issues

**Problem:** Firestore permission denied
```bash
Solution: Check Firestore rules match user authentication
```

**Problem:** Google Sign-In fails
```bash
Solution: Verify SHA-1 fingerprint in Google Cloud Console
```

### Play Store Issues

**Problem:** App rejected for policy violation
```bash
Action:
1. Review rejection reason
2. Update app/privacy policy
3. Resubmit with explanation
```

**Problem:** APK size too large
```bash
Solution: 
1. Enable code minification
2. Remove unused dependencies
3. Optimize image assets
```

## Monitoring Post-Launch

### Key Metrics to Track

| Metric | Target | Frequency |
|--------|--------|-----------|
| Crash Rate | < 0.1% | Daily |
| ANR Rate | < 0.05% | Daily |
| Startup Time | < 3s | Weekly |
| DAU | 100k+ | Weekly |
| Retention (D7) | > 30% | Weekly |
| Rating | ≥ 4.5 | Weekly |

### Incident Response

1. **Alert Received:**
   - Check Crashlytics for error details
   - Assess severity

2. **Severity Assessment:**
   - Critical: > 1% crash rate
   - High: > 0.5% crash rate
   - Medium: > 0.1% crash rate
   - Low: < 0.1% crash rate

3. **Response:**
   - Critical: Deploy hotfix within 4 hours
   - High: Deploy fix within 24 hours
   - Medium: Deploy in next release
   - Low: Monitor and document

---

**Questions?** Contact: devops@visionquest.app
