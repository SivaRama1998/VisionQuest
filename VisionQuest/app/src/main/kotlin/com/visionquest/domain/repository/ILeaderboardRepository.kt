package com.visionquest.domain.repository

import com.visionquest.domain.entity.GameStatistics
import kotlinx.coroutines.flow.Flow

/**
 * Leaderboard repository interface
 */
interface ILeaderboardRepository {
    
    /**
     * Get global leaderboard
     */
    suspend fun getGlobalLeaderboard(limit: Int = 100): Result<List<GameStatistics>>
    
    /**
     * Get global leaderboard as flow
     */
    fun getGlobalLeaderboardFlow(): Flow<List<GameStatistics>>
    
    /**
     * Get friends leaderboard
     */
    suspend fun getFriendsLeaderboard(userId: String): Result<List<GameStatistics>>
    
    /**
     * Get user rank
     */
    suspend fun getUserRank(userId: String): Result<Int>
    
    /**
     * Update leaderboard entry
     */
    suspend fun updateLeaderboardEntry(userId: String): Result<Unit>
}
