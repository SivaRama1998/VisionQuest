package com.visionquest.domain.repository

import com.visionquest.domain.entity.User
import kotlinx.coroutines.flow.Flow

/**
 * User repository interface
 */
interface IUserRepository {
    
    /**
     * Get user profile
     */
    suspend fun getUserProfile(userId: String): Result<User>
    
    /**
     * Update user profile
     */
    suspend fun updateUserProfile(user: User): Result<Unit>
    
    /**
     * Update user vision score
     */
    suspend fun updateVisionScore(userId: String, score: Int): Result<Unit>
    
    /**
     * Update user level
     */
    suspend fun updateLevel(userId: String, level: Int): Result<Unit>
    
    /**
     * Add XP points to user
     */
    suspend fun addXPPoints(userId: String, points: Int): Result<Unit>
    
    /**
     * Update total play time
     */
    suspend fun updatePlayTime(userId: String, additionalTime: Long): Result<Unit>
    
    /**
     * Get current user as flow
     */
    fun getCurrentUserFlow(): Flow<User?>
    
    /**
     * Save local user cache
     */
    suspend fun saveUserLocally(user: User): Result<Unit>
}
