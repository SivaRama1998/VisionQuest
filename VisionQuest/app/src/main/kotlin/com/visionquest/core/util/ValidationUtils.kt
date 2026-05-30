package com.visionquest.core.util

/**
 * Validation utility functions
 */
object ValidationUtils {
    
    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    fun isValidName(name: String): Boolean {
        return name.isNotBlank() && name.length >= 2 && name.length <= 100
    }
    
    fun isValidScore(score: Int): Boolean {
        return score >= 0 && score <= 1000
    }
    
    fun isValidAccuracy(accuracy: Double): Boolean {
        return accuracy >= 0.0 && accuracy <= 100.0
    }
    
    fun isValidDuration(duration: Long): Boolean {
        return duration > 0
    }
    
    fun isValidLevel(level: Int): Boolean {
        return level >= 1 && level <= 999
    }
}
