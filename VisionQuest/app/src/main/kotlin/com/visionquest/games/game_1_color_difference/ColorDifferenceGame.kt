package com.visionquest.games.game_1_color_difference

import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.games.base.BaseGame
import com.visionquest.games.base.RoundData
import kotlin.math.abs
import kotlin.random.Random
import androidx.compose.ui.graphics.Color as ComposeColor

/**
 * Color Difference Detection Game
 * Players must identify the one block with a different color
 */
class ColorDifferenceGame(
    difficulty: GameDifficulty = GameDifficulty.EASY
) : BaseGame(GameType.COLOR_DIFFERENCE, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private val gridSize = when (difficulty) {
        GameDifficulty.TUTORIAL -> 2
        GameDifficulty.PRACTICE -> 3
        GameDifficulty.EASY -> 3
        GameDifficulty.MEDIUM -> 4
        GameDifficulty.HARD -> 4
        GameDifficulty.EXPERT -> 5
        GameDifficulty.MASTER -> 5
    }
    
    private var currentColors: List<Int> = emptyList()
    private var correctAnswerIndex: Int = -1
    private var roundStartTime: Long = 0L
    
    override fun start() {
        super.start()
        currentRound = 0
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        try {
            val selectedIndex = input.toInt()
            val startTime = roundStartTime
            val endTime = System.currentTimeMillis()
            reactionTime = (endTime - startTime).toInt()
            
            val isCorrect = selectedIndex == correctAnswerIndex
            
            if (isCorrect) {
                score += calculateRoundScore()
                accuracy = ((score / (currentRound + 1).toDouble()) / 10.0).coerceIn(0.0, 100.0)
            } else {
                mistakes++
                accuracy = ((accuracy * currentRound - 10) / (currentRound + 1)).coerceIn(0.0, 100.0)
            }
            
            currentRound++
            if (currentRound < totalRounds) {
                generateNextRound()
            } else {
                end()
            }
            
            return isCorrect
        } catch (e: Exception) {
            return false
        }
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(
            roundNumber = currentRound + 1,
            totalRounds = totalRounds,
            data = mapOf(
                "colors" to currentColors,
                "gridSize" to gridSize,
                "correctIndex" to correctAnswerIndex
            )
        )
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        
        // Generate base color
        val baseColor = generateRandomColor()
        
        // Generate colors with varying differences based on difficulty
        val colorDifference = getColorDifferenceThreshold()
        
        val colors = mutableListOf<Int>()
        for (i in 0 until (gridSize * gridSize)) {
            colors.add(baseColor)
        }
        
        // Set one unique color
        correctAnswerIndex = Random.nextInt(0, gridSize * gridSize)
        colors[correctAnswerIndex] = adjustColor(baseColor, colorDifference)
        
        // Shuffle (but keep track of correct answer)
        currentColors = colors
    }
    
    private fun getColorDifferenceThreshold(): Int {
        return when (difficulty) {
            GameDifficulty.TUTORIAL -> 100
            GameDifficulty.PRACTICE -> 80
            GameDifficulty.EASY -> 60
            GameDifficulty.MEDIUM -> 40
            GameDifficulty.HARD -> 25
            GameDifficulty.EXPERT -> 15
            GameDifficulty.MASTER -> 5
        }
    }
    
    private fun generateRandomColor(): Int {
        val r = Random.nextInt(0, 256)
        val g = Random.nextInt(0, 256)
        val b = Random.nextInt(0, 256)
        return (r shl 16) or (g shl 8) or b
    }
    
    private fun adjustColor(color: Int, difference: Int): Int {
        val r = (color shr 16) and 0xFF
        val g = (color shr 8) and 0xFF
        val b = color and 0xFF
        
        val adjustment = difference / 3
        val newR = (r + adjustment).coerceIn(0, 255)
        val newG = (g - adjustment / 2).coerceIn(0, 255)
        val newB = (b + adjustment / 2).coerceIn(0, 255)
        
        return (newR shl 16) or (newG shl 8) or newB
    }
    
    private fun calculateRoundScore(): Int {
        val baseScore = 100
        val speedBonus = when {
            reactionTime < 500 -> 50
            reactionTime < 1000 -> 30
            reactionTime < 2000 -> 10
            else -> 0
        }
        return (baseScore + speedBonus * difficultyMultiplier).toInt()
    }
}
