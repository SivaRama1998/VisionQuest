package com.visionquest.domain.entity

/**
 * Domain entity representing a game session
 */
data class GameSession(
    val sessionId: String,
    val userId: String,
    val gameType: GameType,
    val difficulty: GameDifficulty,
    val score: Int,
    val accuracy: Double,
    val duration: Long,
    val date: Long = System.currentTimeMillis(),
    val mistakes: Int = 0,
    val reactionTime: Int = 0,
    val attempts: Int = 1,
    val isCompleted: Boolean = true
)

enum class GameType {
    COLOR_DIFFERENCE,
    SHAPE_RECOGNITION,
    VISUAL_MEMORY,
    PERIPHERAL_VISION,
    FOCUS_SWITCH,
    MOTION_TRACKING,
    REACTION_SPEED,
    CONTRAST_DETECTION,
    NUMBER_SEARCH,
    LETTER_VISION
}

enum class GameDifficulty {
    TUTORIAL,
    PRACTICE,
    EASY,
    MEDIUM,
    HARD,
    EXPERT,
    MASTER
}
