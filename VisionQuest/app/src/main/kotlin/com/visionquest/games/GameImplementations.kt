package com.visionquest.games

import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.games.base.BaseGame
import com.visionquest.games.base.RoundData
import kotlin.random.Random

/**
 * Game 2: Shape Recognition - Identify the odd shape among similar ones
 */
class ShapeRecognitionGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.SHAPE_RECOGNITION, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var correctShapeIndex = -1
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input.toIntOrNull() == correctShapeIndex
        val reactionTime = System.currentTimeMillis() - roundStartTime
        this.reactionTime = reactionTime.toInt()
        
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
        val shapes = generateShapes()
        return RoundData(currentRound + 1, totalRounds, data = mapOf("shapes" to shapes))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        correctShapeIndex = Random.nextInt(3 + (difficulty.ordinal / 2))
    }
    
    private fun generateShapes(): List<String> {
        val shapeCount = 3 + (difficulty.ordinal / 2)
        val shapes = mutableListOf<String>()
        val baseShape = listOf("circle", "square", "triangle")[Random.nextInt(3)]
        
        repeat(shapeCount) { shapes.add(baseShape) }
        shapes[correctShapeIndex] = getOddShape(baseShape)
        
        return shapes.shuffled()
    }
    
    private fun getOddShape(baseShape: String): String {
        return when (baseShape) {
            "circle" -> listOf("square", "triangle")[Random.nextInt(2)]
            "square" -> listOf("circle", "triangle")[Random.nextInt(2)]
            else -> listOf("circle", "square")[Random.nextInt(2)]
        }
    }
}

/**
 * Game 3: Visual Memory Challenge - Recall and reproduce patterns
 */
class VisualMemoryGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.VISUAL_MEMORY, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var patternLength = 3 + (difficulty.ordinal / 2)
    private var pattern = mutableListOf<Int>()
    private var userPattern = mutableListOf<Int>()
    
    override fun start() {
        super.start()
        generatePattern()
    }
    
    override fun processInput(input: String): Boolean {
        userPattern.add(input.toIntOrNull() ?: -1)
        
        val isCorrect = if (userPattern.size <= pattern.size) {
            userPattern.last() == pattern[userPattern.size - 1]
        } else {
            false
        }
        
        if (!isCorrect || userPattern.size == pattern.size) {
            val success = userPattern == pattern
            if (success) {
                score += (150 * difficultyMultiplier).toInt()
                patternLength++
            } else {
                mistakes++
            }
            accuracy = (accuracy * currentRound + (if (success) 100 else 0)) / (currentRound + 1)
            currentRound++
            userPattern.clear()
            
            if (currentRound < totalRounds) generatePattern() else end()
            return success
        }
        return isCorrect
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(currentRound + 1, totalRounds, data = mapOf("pattern" to pattern.toList()))
    }
    
    private fun generatePattern() {
        pattern.clear()
        patternLength = 3 + (difficulty.ordinal / 2) + (currentRound / 3)
        repeat(patternLength) { pattern.add(Random.nextInt(9)) }
    }
}

/**
 * Game 4: Peripheral Vision Test - Detect objects at screen edges
 */
class PeripheralVisionGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.PERIPHERAL_VISION, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var targetPosition = 0
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input.toIntOrNull() == targetPosition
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
        return RoundData(currentRound + 1, totalRounds, data = mapOf("targetPos" to targetPosition))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        targetPosition = Random.nextInt(8) // 8 edges/positions
    }
}

/**
 * Game 5: Focus Switch Challenge - Rapid near-far focus transitions
 */
class FocusSwitchGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.FOCUS_SWITCH, difficulty) {
    
    private val totalRounds = 15
    private var currentRound = 0
    private var currentFocus = "near"
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val isCorrect = input == currentFocus
        this.reactionTime = (System.currentTimeMillis() - roundStartTime).toInt()
        
        if (isCorrect) {
            score += (80 * difficultyMultiplier).toInt()
        } else {
            mistakes++
        }
        accuracy = (accuracy * currentRound + (if (isCorrect) 100 else 0)) / (currentRound + 1)
        currentRound++
        
        if (currentRound < totalRounds) generateNextRound() else end()
        return isCorrect
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(currentRound + 1, totalRounds, data = mapOf("focus" to currentFocus))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        currentFocus = if (Random.nextBoolean()) "near" else "far"
    }
}

/**
 * Game 6: Motion Tracking - Track moving targets
 */
class MotionTrackingGame(difficulty: GameDifficulty = GameDifficulty.EASY) : 
    BaseGame(GameType.MOTION_TRACKING, difficulty) {
    
    private val totalRounds = 10
    private var currentRound = 0
    private var targetTrajectory = emptyList<Pair<Float, Float>>()
    private var roundStartTime = 0L
    
    override fun start() {
        super.start()
        generateNextRound()
    }
    
    override fun processInput(input: String): Boolean {
        val parts = input.split(",")
        val userX = parts.getOrNull(0)?.toFloatOrNull() ?: 0f
        val userY = parts.getOrNull(1)?.toFloatOrNull() ?: 0f
        
        val accuracyMeasure = calculateTrackingAccuracy(userX, userY)
        score += (accuracyMeasure * difficultyMultiplier).toInt()
        accuracy = (accuracy * currentRound + accuracyMeasure) / (currentRound + 1)
        currentRound++
        
        if (currentRound < totalRounds) generateNextRound() else end()
        return accuracyMeasure > 70
    }
    
    override fun getCurrentRound(): RoundData {
        return RoundData(currentRound + 1, totalRounds, data = mapOf("trajectory" to targetTrajectory))
    }
    
    private fun generateNextRound() {
        roundStartTime = System.currentTimeMillis()
        targetTrajectory = generateTrajectory()
    }
    
    private fun generateTrajectory(): List<Pair<Float, Float>> {
        return (0..20).map { Random.nextFloat() to Random.nextFloat() }
    }
    
    private fun calculateTrackingAccuracy(userX: Float, userY: Float): Double {
        return 100.0 - (kotlin.math.abs(userX - 0.5f) + kotlin.math.abs(userY - 0.5f)) * 100
    }
}
