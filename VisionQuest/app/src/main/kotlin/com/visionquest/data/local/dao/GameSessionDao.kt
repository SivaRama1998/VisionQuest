package com.visionquest.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.visionquest.data.local.entity.GameSessionEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for GameSession entity
 */
@Dao
interface GameSessionDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGameSession(session: GameSessionEntity)
    
    @Update
    suspend fun updateGameSession(session: GameSessionEntity)
    
    @Delete
    suspend fun deleteGameSession(session: GameSessionEntity)
    
    @Query("SELECT * FROM game_sessions WHERE sessionId = :sessionId LIMIT 1")
    suspend fun getGameSessionById(sessionId: String): GameSessionEntity?
    
    @Query("SELECT * FROM game_sessions WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    suspend fun getGameHistory(userId: String, limit: Int): List<GameSessionEntity>
    
    @Query("SELECT * FROM game_sessions WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    fun getGameHistoryFlow(userId: String, limit: Int): Flow<List<GameSessionEntity>>
    
    @Query("SELECT * FROM game_sessions WHERE userId = :userId AND gameType = :gameType ORDER BY score DESC LIMIT :limit")
    suspend fun getHighScores(userId: String, gameType: String, limit: Int): List<GameSessionEntity>
    
    @Query("SELECT * FROM game_sessions WHERE userId = :userId ORDER BY date DESC LIMIT 1")
    suspend fun getLatestGameSession(userId: String): GameSessionEntity?
    
    @Query("SELECT COUNT(*) FROM game_sessions WHERE userId = :userId AND gameType = :gameType")
    suspend fun getGameCount(userId: String, gameType: String): Int
    
    @Query("SELECT AVG(score) FROM game_sessions WHERE userId = :userId AND gameType = :gameType")
    suspend fun getAverageScore(userId: String, gameType: String): Double?
    
    @Query("SELECT AVG(accuracy) FROM game_sessions WHERE userId = :userId AND gameType = :gameType")
    suspend fun getAverageAccuracy(userId: String, gameType: String): Double?
    
    @Query("SELECT MAX(score) FROM game_sessions WHERE userId = :userId AND gameType = :gameType")
    suspend fun getHighScore(userId: String, gameType: String): Int?
    
    @Query("SELECT SUM(duration) FROM game_sessions WHERE userId = :userId AND gameType = :gameType")
    suspend fun getTotalGameTime(userId: String, gameType: String): Long?
    
    @Query("DELETE FROM game_sessions WHERE sessionId = :sessionId")
    suspend fun deleteById(sessionId: String)
    
    @Query("DELETE FROM game_sessions WHERE userId = :userId")
    suspend fun deleteUserGameSessions(userId: String)
    
    @Query("DELETE FROM game_sessions")
    suspend fun clearAllSessions()
}
