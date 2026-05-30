package com.visionquest.domain.entity

/**
 * Domain entity representing a user
 */
data class User(
    val uid: String,
    val name: String,
    val email: String,
    val avatarUrl: String = "",
    val visionScore: Int = 0,
    val currentLevel: Int = 1,
    val totalPlayTime: Long = 0L,
    val xpPoints: Int = 0,
    val registrationDate: Long = System.currentTimeMillis(),
    val lastLogin: Long = System.currentTimeMillis(),
    val isDarkModeEnabled: Boolean = false,
    val isSoundEnabled: Boolean = true,
    val isMusicEnabled: Boolean = true,
    val notificationsEnabled: Boolean = true
)
