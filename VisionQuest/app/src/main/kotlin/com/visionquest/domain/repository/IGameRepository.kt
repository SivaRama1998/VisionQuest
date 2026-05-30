package com.visionquest.domain.repository

import com.visionquest.domain.entity.GameSession
import com.visionquest.domain.entity.GameType
import kotlinx.coroutines.flow.Flow

/**
 * Game repository interface
 */
interface IGameRepository {
    
    /**
     * Start a new game session
     */
    suspend fun startGameSession(userId: String, gameType: GameType): Result<GameSession>
    
    /**
     * Save completed game session
     */
    suspend fun saveGameSession(gameSession: GameSession): Result<Unit>
    
    /**
     * Get user game history
     */
    suspend fun getGameHistory(userId: String, limit: Int = 100): Result<List<GameSession>>
    
    /**
     * Get game history as flow
     */
    fun getGameHistoryFlow(userId: String): Flow<List<GameSession>>
    
    /**
     * Get high scores for a specific game type
     */
    suspend fun getHighScores(userId: String, gameType: GameType): Result<List<GameSession>>
    
    /**
     * Get game statistics
     */
    suspend fun getGameStatistics(userId: String): Result<Map<GameType, GameStats>>
    
    /**
     * Delete game session
     */
    suspend fun deleteGameSession(sessionId: String): Result<Unit>
}

data class GameStats(
    val gameType: GameType,
    val totalGamesPlayed: Int,
    val averageScore: Int,
    val averageAccuracy: Double,
    val highScore: Int,
    val totalTime: Long
)
