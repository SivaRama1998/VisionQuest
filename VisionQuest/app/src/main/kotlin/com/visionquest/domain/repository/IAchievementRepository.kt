package com.visionquest.domain.repository

import com.visionquest.domain.entity.Achievement
import com.visionquest.domain.entity.AchievementType
import kotlinx.coroutines.flow.Flow

/**
 * Achievement repository interface
 */
interface IAchievementRepository {
    
    /**
     * Unlock an achievement
     */
    suspend fun unlockAchievement(userId: String, achievementType: AchievementType): Result<Unit>
    
    /**
     * Get user achievements
     */
    suspend fun getUserAchievements(userId: String): Result<List<Achievement>>
    
    /**
     * Get user achievements as flow
     */
    fun getUserAchievementsFlow(userId: String): Flow<List<Achievement>>
    
    /**
     * Check if achievement is unlocked
     */
    suspend fun isAchievementUnlocked(userId: String, achievementType: AchievementType): Result<Boolean>
    
    /**
     * Get achievement progress
     */
    suspend fun getAchievementProgress(userId: String, achievementType: AchievementType): Result<Int>
}
