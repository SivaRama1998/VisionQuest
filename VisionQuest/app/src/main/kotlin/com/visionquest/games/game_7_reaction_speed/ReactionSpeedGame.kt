package com.visionquest.games.game_7_reaction_speed

import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.games.base.BaseGame
import com.visionquest.games.base.RoundData
import kotlin.random.Random

/**
 * Reaction Speed Test Game
 * Players tap when stimuli appear - measures reaction time
 */
class ReactionSpeedGame(
    difficulty: GameDifficulty = GameDifficulty.EASY
) : BaseGame(GameType.REACTION_SPEED, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var stimulusAppearTime: Long = 0L
    private var isWaiting = true
    private var delayBetweenRounds = 2000L // milliseconds
    
    override fun start() {
        super.start()
        currentRound = 0
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        return try {
            if (isWaiting) {
                return false // Too early, no stimulus yet
            }
            
            val reactionTimeMs = (System.currentTimeMillis() - stimulusAppearTime).toInt()
            this.reactionTime = reactionTimeMs
            
            val isWithinThreshold = reactionTimeMs <= 1000
            
            if (isWithinThreshold) {
                score += calculateReactionScore(reactionTimeMs)
                updateAccuracy(true)
            } else {
                mistakes++
                updateAccuracy(false)
            }
            
            currentRound++
            if (currentRound < totalRounds) {
                generateNextRound()
            } else {
                end()
            }
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(
            roundNumber = currentRound + 1,
            totalRounds = totalRounds,
            data = mapOf(
                "isWaiting" to isWaiting,
                "stimulusVisible" to !isWaiting,
                "delayMs" to delayBetweenRounds
            )
        )
    }
    
    fun setStimulusVisible() {
        isWaiting = false
        stimulusAppearTime = System.currentTimeMillis()
    }
    
    private fun generateNextRound() {
        isWaiting = true
        delayBetweenRounds = (Random.nextLong(1000, 3000))
    }
    
    private fun calculateReactionScore(reactionTimeMs: Int): Int {
        // Better reaction time = higher score
        return when {
            reactionTimeMs <= 150 -> (200 * difficultyMultiplier).toInt()
            reactionTimeMs <= 250 -> (150 * difficultyMultiplier).toInt()
            reactionTimeMs <= 400 -> (100 * difficultyMultiplier).toInt()
            reactionTimeMs <= 600 -> (50 * difficultyMultiplier).toInt()
            else -> (25 * difficultyMultiplier).toInt()
        }
    }
    
    private fun updateAccuracy(isCorrect: Boolean) {
        if (currentRound == 0) {
            accuracy = if (isCorrect) 100.0 else 0.0
        } else {
            accuracy = ((accuracy * currentRound + (if (isCorrect) 100 else 0)) / (currentRound + 1))
        }
    }
}
