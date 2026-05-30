package com.visionquest.games.scoring

import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameType
import com.visionquest.domain.entity.VisionCategory
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

/**
 * Unit tests for VisionScoreCalculator
 */
class VisionScoreCalculatorTest {
    
    @Test
    fun testCalculateGameScore_PerfectAccuracy() {
        val score = VisionScoreCalculator.calculateGameScore(
            accuracy = 100.0,
            reactionTimeMs = 200,
            mistakes = 0,
            difficulty = GameDifficulty.EASY
        )
        
        assertNotNull(score)
        assertEquals(score > 0, true)
    }
    
    @Test
    fun testCalculateGameScore_WithMistakes() {
        val score = VisionScoreCalculator.calculateGameScore(
            accuracy = 80.0,
            reactionTimeMs = 400,
            mistakes = 2,
            difficulty = GameDifficulty.MEDIUM
        )
        
        assertNotNull(score)
        assertEquals(score > 0, true)
    }
    
    @Test
    fun testCalculateOverallVisionScore() {
        val gameScores = mapOf(
            GameType.COLOR_DIFFERENCE to 800,
            GameType.SHAPE_RECOGNITION to 750,
            GameType.VISUAL_MEMORY to 700,
            GameType.PERIPHERAL_VISION to 720,
            GameType.FOCUS_SWITCH to 680,
            GameType.MOTION_TRACKING to 740
        )
        
        val visionScore = VisionScoreCalculator.calculateOverallVisionScore(gameScores)
        
        assertNotNull(visionScore)
        assertEquals(visionScore.totalScore > 0, true)
        assertEquals(visionScore.category, VisionCategory.ADVANCED)
    }
    
    @Test
    fun testGetScoreThreshold_Easy() {
        val threshold = VisionScoreCalculator.getScoreThreshold(GameDifficulty.EASY)
        assertEquals(threshold, 60)
    }
    
    @Test
    fun testGetScoreThreshold_Master() {
        val threshold = VisionScoreCalculator.getScoreThreshold(GameDifficulty.MASTER)
        assertEquals(threshold, 95)
    }
    
    @Test
    fun testCalculateXPReward() {
        val xp = VisionScoreCalculator.calculateXPReward(
            finalScore = 500,
            accuracy = 90.0,
            difficulty = GameDifficulty.HARD
        )
        
        assertNotNull(xp)
        assertEquals(xp > 0, true)
    }
}
