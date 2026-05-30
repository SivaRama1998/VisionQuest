package com.visionquest.games.base

import com.visionquest.core.util.Logger
import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import kotlin.math.pow

/**
 * Base abstract class for all games
 */
abstract class BaseGame(
    protected val gameType: GameType,
    protected val difficulty: GameDifficulty
) {
    
    protected var score: Int = 0
    protected var accuracy: Double = 100.0
    protected var reactionTime: Int = 0
    protected var mistakes: Int = 0
    protected var startTime: Long = 0L
    protected var endTime: Long = 0L
    
    protected val difficultyMultiplier: Float
        get() = when (difficulty) {
            GameDifficulty.TUTORIAL -> 0.5f
            GameDifficulty.PRACTICE -> 0.75f
            GameDifficulty.EASY -> 1.0f
            GameDifficulty.MEDIUM -> 1.5f
            GameDifficulty.HARD -> 2.0f
            GameDifficulty.EXPERT -> 2.5f
            GameDifficulty.MASTER -> 3.0f
        }
    
    open fun start() {
        startTime = System.currentTimeMillis()
        Logger.d("Game started: $gameType - $difficulty")
    }
    
    open fun end() {
        endTime = System.currentTimeMillis()
        Logger.d("Game ended: $gameType - Final score: $score")
    }
    
    open fun calculateFinalScore(): Int {
        val baseScore = (score * accuracy / 100.0 * difficultyMultiplier).toInt()
        return baseScore.coerceIn(0, 1000)
    }
    
    open fun getDuration(): Long {
        return if (endTime > 0 && startTime > 0) {
            endTime - startTime
        } else {
            0L
        }
    }
    
    open fun getGameState(): GameState {
        return GameState(
            score = score,
            accuracy = accuracy,
            mistakes = mistakes,
            reactionTime = reactionTime,
            duration = getDuration(),
            difficulty = difficulty
        )
    }
    
    open fun reset() {
        score = 0
        accuracy = 100.0
        reactionTime = 0
        mistakes = 0
        startTime = 0L
        endTime = 0L
    }
    
    /**
     * Called when user provides an answer/interaction
     */
    abstract fun processInput(input: String): Boolean
    
    /**
     * Get current round data to display to user
     */
    abstract fun getCurrentRound(): RoundData
}

data class GameState(
    val score: Int,
    val accuracy: Double,
    val mistakes: Int,
    val reactionTime: Int,
    val duration: Long,
    val difficulty: GameDifficulty
)

data class RoundData(
    val roundNumber: Int,
    val totalRounds: Int,
    val timeLimit: Int = 30,
    val data: Map<String, Any> = emptyMap()
)
