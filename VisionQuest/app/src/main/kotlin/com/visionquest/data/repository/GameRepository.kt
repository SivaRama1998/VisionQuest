package com.visionquest.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.core.util.Logger
import com.visionquest.data.local.dao.GameSessionDao
import com.visionquest.data.mapper.GameSessionMapper
import com.visionquest.domain.entity.GameSession
import com.visionquest.domain.entity.GameType
import com.visionquest.domain.exception.DataException
import com.visionquest.domain.exception.NetworkException
import com.visionquest.domain.repository.IGameRepository
import com.visionquest.domain.repository.GameStats
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject

/**
 * Implementation of IGameRepository
 */
class GameRepository @Inject constructor(
    private val gameSessionDao: GameSessionDao,
    private val firestore: FirebaseFirestore
) : IGameRepository {
    
    override suspend fun startGameSession(userId: String, gameType: GameType): Result<GameSession> {
        return try {
            val sessionId = UUID.randomUUID().toString()
            // Session will be created with initial values, to be completed later
            Result.success(
                GameSession(
                    sessionId = sessionId,
                    userId = userId,
                    gameType = gameType,
                    difficulty = com.visionquest.domain.entity.GameDifficulty.EASY,
                    score = 0,
                    accuracy = 0.0,
                    duration = 0L,
                    isCompleted = false
                )
            )
        } catch (e: Exception) {
            Logger.e("Failed to start game session", e)
            Result.failure(DataException("Failed to start game session: ${e.message}"))
        }
    }
    
    override suspend fun saveGameSession(gameSession: GameSession): Result<Unit> {
        return try {
            // Save locally
            gameSessionDao.insertGameSession(GameSessionMapper.toEntity(gameSession))
            
            // Save remotely
            firestore.collection("gameSessions")
                .document(gameSession.sessionId)
                .set(gameSession)
                .await()
            
            Logger.i("Game session saved: ${gameSession.sessionId}")
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to save game session", e)
            Result.failure(NetworkException("Failed to save game session: ${e.message}"))
        }
    }
    
    override suspend fun getGameHistory(userId: String, limit: Int): Result<List<GameSession>> {
        return try {
            val sessions = gameSessionDao.getGameHistory(userId, limit)
            Result.success(GameSessionMapper.toDomainList(sessions))
        } catch (e: Exception) {
            Logger.e("Failed to get game history", e)
            Result.failure(DataException("Failed to get game history: ${e.message}"))
        }
    }
    
    override fun getGameHistoryFlow(userId: String): Flow<List<GameSession>> {
        return gameSessionDao.getGameHistoryFlow(userId, 100)
            .map { GameSessionMapper.toDomainList(it) }
    }
    
    override suspend fun getHighScores(userId: String, gameType: GameType): Result<List<GameSession>> {
        return try {
            val sessions = gameSessionDao.getHighScores(userId, gameType.name, 10)
            Result.success(GameSessionMapper.toDomainList(sessions))
        } catch (e: Exception) {
            Logger.e("Failed to get high scores", e)
            Result.failure(DataException("Failed to get high scores: ${e.message}"))
        }
    }
    
    override suspend fun getGameStatistics(userId: String): Result<Map<GameType, GameStats>> {
        return try {
            val stats = mutableMapOf<GameType, GameStats>()
            
            for (gameType in GameType.values()) {
                val count = gameSessionDao.getGameCount(userId, gameType.name)
                val avgScore = gameSessionDao.getAverageScore(userId, gameType.name)?.toInt() ?: 0
                val avgAccuracy = gameSessionDao.getAverageAccuracy(userId, gameType.name) ?: 0.0
                val highScore = gameSessionDao.getHighScore(userId, gameType.name) ?: 0
                val totalTime = gameSessionDao.getTotalGameTime(userId, gameType.name) ?: 0L
                
                stats[gameType] = GameStats(
                    gameType = gameType,
                    totalGamesPlayed = count,
                    averageScore = avgScore,
                    averageAccuracy = avgAccuracy,
                    highScore = highScore,
                    totalTime = totalTime
                )
            }
            
            Result.success(stats)
        } catch (e: Exception) {
            Logger.e("Failed to get game statistics", e)
            Result.failure(DataException("Failed to get game statistics: ${e.message}"))
        }
    }
    
    override suspend fun deleteGameSession(sessionId: String): Result<Unit> {
        return try {
            gameSessionDao.deleteById(sessionId)
            firestore.collection("gameSessions")
                .document(sessionId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to delete game session", e)
            Result.failure(DataException("Failed to delete game session: ${e.message}"))
        }
    }
}
