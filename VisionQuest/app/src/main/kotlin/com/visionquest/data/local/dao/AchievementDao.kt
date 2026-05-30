package com.visionquest.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.visionquest.data.local.entity.AchievementEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Achievement entity
 */
@Dao
interface AchievementDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(achievement: AchievementEntity)
    
    @Update
    suspend fun updateAchievement(achievement: AchievementEntity)
    
    @Delete
    suspend fun deleteAchievement(achievement: AchievementEntity)
    
    @Query("SELECT * FROM achievements WHERE achievementId = :achievementId LIMIT 1")
    suspend fun getAchievementById(achievementId: String): AchievementEntity?
    
    @Query("SELECT * FROM achievements WHERE userId = :userId ORDER BY unlockedDate DESC")
    suspend fun getUserAchievements(userId: String): List<AchievementEntity>
    
    @Query("SELECT * FROM achievements WHERE userId = :userId ORDER BY unlockedDate DESC")
    fun getUserAchievementsFlow(userId: String): Flow<List<AchievementEntity>>
    
    @Query("SELECT * FROM achievements WHERE userId = :userId AND achievementType = :achievementType LIMIT 1")
    suspend fun getAchievementByType(userId: String, achievementType: String): AchievementEntity?
    
    @Query("SELECT COUNT(*) FROM achievements WHERE userId = :userId AND achievementType = :achievementType")
    suspend fun isAchievementUnlocked(userId: String, achievementType: String): Int
    
    @Query("SELECT COUNT(*) FROM achievements WHERE userId = :userId")
    suspend fun getAchievementCount(userId: String): Int
    
    @Query("DELETE FROM achievements WHERE achievementId = :achievementId")
    suspend fun deleteById(achievementId: String)
    
    @Query("DELETE FROM achievements WHERE userId = :userId")
    suspend fun deleteUserAchievements(userId: String)
    
    @Query("DELETE FROM achievements")
    suspend fun clearAllAchievements()
}
