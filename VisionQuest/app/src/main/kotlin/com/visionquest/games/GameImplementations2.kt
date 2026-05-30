package com.visionquest.games

import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.games.base.BaseGame
import com.visionquest.games.base.RoundData
import kotlin.random.Random

/**
 * Game 8: Contrast Detection - Detect low-contrast elements
 */
class ContrastDetectionGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.CONTRAST_DETECTION, difficulty) {
    
    private val totalRounds = 12
    private var currentRound = 0
    private var contrastLevel = 0
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input == "detected"
        this.reactionTime = (System.currentTimeMillis() - roundStartTime).toInt()
        
        if (isCorrect) {
            score += (120 * difficultyMultiplier).toInt()
        } else {
            mistakes++
        }
        accuracy = (accuracy * currentRound + (if (isCorrect) 100 else 0)) / (currentRound + 1)
        currentRound++
        
        if (currentRound < totalRounds) generateNextRound() else end()
        return isCorrect
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(currentRound + 1, totalRounds, data = mapOf("contrast" to contrastLevel))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        contrastLevel = when (difficulty) {
            GameDifficulty.TUTORIAL -> 80 - (currentRound * 2)
            GameDifficulty.PRACTICE -> 70 - (currentRound * 2)
            GameDifficulty.EASY -> 60 - (currentRound * 2)
            GameDifficulty.MEDIUM -> 50 - (currentRound * 2)
            GameDifficulty.HARD -> 40 - (currentRound * 2)
            GameDifficulty.EXPERT -> 30 - (currentRound * 1)
            GameDifficulty.MASTER -> 20 - (currentRound * 1)
        }.coerceIn(5, 100)
    }
}

/**
 * Game 9: Number Search - Find specific number among many
 */
class NumberSearchGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.NUMBER_SEARCH, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var targetNumber = 0
    private var gridSize = 4 + difficulty.ordinal
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input.toIntOrNull() == targetNumber
        this.reactionTime = (System.currentTimeMillis() - roundStartTime).toInt()
        
        if (isCorrect) {
            score += (110 * difficultyMultiplier).toInt()
        } else {
            mistakes++
        }
        accuracy = (accuracy * currentRound + (if (isCorrect) 100 else 0)) / (currentRound + 1)
        currentRound++
        
        if (currentRound < totalRounds) generateNextRound() else end()
        return isCorrect
    }
    
    override fun getCurrentRound(): RoundData {
        val numbers = generateNumberGrid()
        return RoundData(currentRound + 1, totalRounds, data = mapOf(
            "target" to targetNumber,
            "numbers" to numbers,
            "gridSize" to gridSize
        ))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        targetNumber = Random.nextInt(10, 99)
    }
    
    private fun generateNumberGrid(): List<Int> {
        val grid = mutableListOf<Int>()
        repeat(gridSize * gridSize) { grid.add(Random.nextInt(10, 99)) }
        val randomIndex = Random.nextInt(grid.size)
        grid[randomIndex] = targetNumber
        return grid
    }
}

/**
 * Game 10: Letter Vision Test - Visual acuity (like eye chart)
 */
class LetterVisionGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.LETTER_VISION, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var displayedLetter = ""
    private var fontSize = 48f
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input.uppercase() == displayedLetter
        this.reactionTime = (System.currentTimeMillis() - roundStartTime).toInt()
        
        if (isCorrect) {
            score += (100 * difficultyMultiplier).toInt()
        } else {
            mistakes++
        }
        accuracy = (accuracy * currentRound + (if (isCorrect) 100 else 0)) / (currentRound + 1)
        currentRound++
        
        if (currentRound < totalRounds) generateNextRound() else end()
        return isCorrect
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(currentRound + 1, totalRounds, data = mapOf(
            "letter" to displayedLetter,
            "fontSize" to fontSize
        ))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        displayedLetter = ('A'..'Z').random().toString()
        fontSize = when (difficulty) {
            GameDifficulty.TUTORIAL -> 72f
            GameDifficulty.PRACTICE -> 60f
            GameDifficulty.EASY -> 48f
            GameDifficulty.MEDIUM -> 36f
            GameDifficulty.HARD -> 24f
            GameDifficulty.EXPERT -> 16f
            GameDifficulty.MASTER -> 12f
        }
    }
}
