package com.visionquest.domain.entity

/**
 * Domain entity representing user achievements
 */
data class Achievement(
    val achievementId: String,
    val userId: String,
    val achievementType: AchievementType,
    val unlockedDate: Long = System.currentTimeMillis(),
    val title: String,
    val description: String,
    val icon: String = ""
)

enum class AchievementType {
    FIRST_GAME,
    HUNDRED_CORRECT,
    FAST_REACTOR,
    MEMORY_MASTER,
    COLOR_EXPERT,
    VISION_CHAMPION,
    SHAPE_MASTER,
    PERFECT_ACCURACY,
    SPEED_DEMON,
    WEEK_STREAK,
    MONTH_ACTIVE,
    THOUSAND_XP,
    MASTER_DIFFICULTY,
    ALL_GAMES_PLAYED,
    LEADERBOARD_TOP_10,
    FLAWLESS_GAME
}
