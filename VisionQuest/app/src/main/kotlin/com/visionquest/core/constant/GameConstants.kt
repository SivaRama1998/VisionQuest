package com.visionquest.core.constant

/**
 * Game-specific constants
 */
object GameConstants {
    
    // Difficulty multipliers for scoring
    const val TUTORIAL_MULTIPLIER = 0.5f
    const val PRACTICE_MULTIPLIER = 0.75f
    const val EASY_MULTIPLIER = 1.0f
    const val MEDIUM_MULTIPLIER = 1.5f
    const val HARD_MULTIPLIER = 2.0f
    const val EXPERT_MULTIPLIER = 2.5f
    const val MASTER_MULTIPLIER = 3.0f
    
    // Score thresholds
    const val SCORE_THRESHOLD_PERFECT = 95
    const val SCORE_THRESHOLD_EXCELLENT = 80
    const val SCORE_THRESHOLD_GOOD = 60
    const val SCORE_THRESHOLD_FAIR = 40
    const val SCORE_THRESHOLD_POOR = 20
    
    // Vision score scale (0-1000)
    const val MAX_VISION_SCORE = 1000
    
    // XP rewards
    const val XP_WIN = 50
    const val XP_PERFECT = 100
    const val XP_STREAK = 10
    const val XP_DAILY_CHALLENGE = 200
}
