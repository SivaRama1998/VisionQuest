package com.visionquest.core.constant

/**
 * Application-wide constants
 */
object AppConstants {
    
    const val DATABASE_NAME = "visionquest_db"
    const val DATABASE_EXPORT_VERSION = 1L
    
    // Preferences
    const val PREFERENCES_NAME = "visionquest_prefs"
    const val KEY_USER_ID = "user_id"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    const val KEY_DARK_MODE = "dark_mode"
    
    // Google Sign-In
    const val GOOGLE_SIGN_IN_REQUEST_CODE = 9001
    
    // Firebase
    const val FIREBASE_COLLECTION_USERS = "users"
    const val FIREBASE_COLLECTION_GAME_SESSIONS = "gameSessions"
    const val FIREBASE_COLLECTION_ACHIEVEMENTS = "achievements"
    const val FIREBASE_COLLECTION_LEADERBOARD = "leaderboard"
    
    // Game settings
    const val DEFAULT_ROUNDS_PER_GAME = 10
    const val DEFAULT_TIMEOUT_SECONDS = 30
    
    // Sync
    const val SYNC_INTERVAL_MINUTES = 15L
    const val NOTIFICATION_CHECK_INTERVAL_MINUTES = 60L
    
    // Session
    const val SESSION_TIMEOUT_MINUTES = 30L
}
