package com.visionquest.domain.entity

/**
 * Represents daily challenge
 */
data class DailyChallenge(
    val challengeId: String,
    val userId: String,
    val gameType: GameType,
    val targetScore: Int,
    val completed: Boolean = false,
    val date: Long = System.currentTimeMillis(),
    val reward: Int = 100 // XP reward
)

/**
 * Overall vision score breakdown
 */
data class VisionScore(
    val totalScore: Int, // 0-1000
    val colorScore: Int,
    val memoryScore: Int,
    val focusScore: Int,
    val contrastScore: Int,
    val reactionScore: Int,
    val trackingScore: Int,
    val category: VisionCategory = VisionCategory.fromScore(totalScore)
)

enum class VisionCategory {
    BEGINNER,     // 0-200
    INTERMEDIATE, // 200-400
    ADVANCED,     // 400-600
    EXPERT,       // 600-800
    ELITE;        // 800-1000

    companion object {
        fun fromScore(score: Int): VisionCategory {
            return when (score) {
                in 0..199 -> BEGINNER
                in 200..399 -> INTERMEDIATE
                in 400..599 -> ADVANCED
                in 600..799 -> EXPERT
                else -> ELITE
            }
        }
    }
}

/**
 * Game statistics for leaderboard
 */
data class GameStatistics(
    val userId: String,
    val userName: String,
    val userAvatar: String = "",
    val visionScore: Int,
    val rank: Int,
    val totalGamesPlayed: Int,
    val averageAccuracy: Double,
    val totalXP: Int
)
