package com.visionquest.games.scoring

import com.visionquest.core.util.Logger
import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.domain.entity.VisionScore
import com.visionquest.domain.entity.VisionCategory
import kotlin.math.roundToInt

/**
 * Calculates overall vision score based on all game results
 */
object VisionScoreCalculator {
    
    /**
     * Calculate individual game score contribution
     */
    fun calculateGameScore(
        accuracy: Double,
        reactionTimeMs: Int,
        mistakes: Int,
        difficulty: GameDifficulty
    ): Int {
        // Base score from accuracy (0-100 scale)
        val accuracyScore = (accuracy * 100).toInt().coerceIn(0, 100)
        
        // Reaction time bonus (faster is better)
        val reactionBonus = when {
            reactionTimeMs < 200 -> 50
            reactionTimeMs < 300 -> 40
            reactionTimeMs < 500 -> 30
            reactionTimeMs < 800 -> 20
            else -> 10
        }
        
        // Mistakes penalty
        val mistakePenalty = mistakes * 10
        
        // Difficulty multiplier
        val difficultyMultiplier = when (difficulty) {
            GameDifficulty.TUTORIAL -> 0.5f
            GameDifficulty.PRACTICE -> 0.75f
            GameDifficulty.EASY -> 1.0f
            GameDifficulty.MEDIUM -> 1.5f
            GameDifficulty.HARD -> 2.0f
            GameDifficulty.EXPERT -> 2.5f
            GameDifficulty.MASTER -> 3.0f
        }
        
        val score = ((accuracyScore + reactionBonus - mistakePenalty) * difficultyMultiplier).toInt()
        return score.coerceIn(0, 1000)
    }
    
    /**
     * Calculate overall vision score from individual game scores
     */
    fun calculateOverallVisionScore(gameScores: Map<GameType, Int>): VisionScore {
        // Weight different game types
        val colorScore = gameScores[GameType.COLOR_DIFFERENCE] ?: 0
        val memoryScore = gameScores[GameType.VISUAL_MEMORY] ?: 0
        val focusScore = gameScores[GameType.FOCUS_SWITCH] ?: 0
        val contrastScore = gameScores[GameType.CONTRAST_DETECTION] ?: 0
        val reactionScore = gameScores[GameType.REACTION_SPEED] ?: 0
        val trackingScore = gameScores[GameType.MOTION_TRACKING] ?: 0
        
        // Calculate weighted average
        val totalScore = (
            colorScore * 0.20 +
            memoryScore * 0.20 +
            focusScore * 0.15 +
            contrastScore * 0.15 +
            reactionScore * 0.15 +
            trackingScore * 0.15
        ).roundToInt().coerceIn(0, 1000)
        
        return VisionScore(
            totalScore = totalScore,
            colorScore = colorScore,
            memoryScore = memoryScore,
            focusScore = focusScore,
            contrastScore = contrastScore,
            reactionScore = reactionScore,
            trackingScore = trackingScore,
            category = VisionCategory.fromScore(totalScore)
        )
    }
    
    /**
     * Get difficulty-based score threshold
     */
    fun getScoreThreshold(difficulty: GameDifficulty): Int {
        return when (difficulty) {
            GameDifficulty.TUTORIAL -> 40
            GameDifficulty.PRACTICE -> 50
            GameDifficulty.EASY -> 60
            GameDifficulty.MEDIUM -> 70
            GameDifficulty.HARD -> 80
            GameDifficulty.EXPERT -> 90
            GameDifficulty.MASTER -> 95
        }
    }
    
    /**
     * Calculate XP reward
     */
    fun calculateXPReward(finalScore: Int, accuracy: Double, difficulty: GameDifficulty): Int {
        val baseXP = 50
        val scoreBonus = (finalScore / 100).coerceIn(0, 10)
        val accuracyBonus = if (accuracy >= 90) 20 else if (accuracy >= 75) 10 else 0
        val difficultyBonus = when (difficulty) {
            GameDifficulty.TUTORIAL -> 0
            GameDifficulty.PRACTICE -> 5
            GameDifficulty.EASY -> 10
            GameDifficulty.MEDIUM -> 20
            GameDifficulty.HARD -> 30
            GameDifficulty.EXPERT -> 40
            GameDifficulty.MASTER -> 50
        }
        
        return baseXP + scoreBonus + accuracyBonus + difficultyBonus
    }
}
