package com.visionquest.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.core.util.Logger
import com.visionquest.data.local.dao.AchievementDao
import com.visionquest.data.mapper.AchievementMapper
import com.visionquest.domain.entity.Achievement
import com.visionquest.domain.entity.AchievementType
import com.visionquest.domain.exception.DataException
import com.visionquest.domain.exception.NetworkException
import com.visionquest.domain.repository.IAchievementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject

/**
 * Implementation of IAchievementRepository
 */
class AchievementRepository @Inject constructor(
    private val achievementDao: AchievementDao,
    private val firestore: FirebaseFirestore
) : IAchievementRepository {
    
    private val achievementTitles = mapOf(
        AchievementType.FIRST_GAME to "First Step",
        AchievementType.HUNDRED_CORRECT to "Century",
        AchievementType.FAST_REACTOR to "Speed Demon",
        AchievementType.MEMORY_MASTER to "Memory Master",
        AchievementType.COLOR_EXPERT to "Color Expert",
        AchievementType.VISION_CHAMPION to "Vision Champion",
        AchievementType.SHAPE_MASTER to "Shape Master",
        AchievementType.PERFECT_ACCURACY to "Perfect Aim",
        AchievementType.SPEED_DEMON to "Lightning Quick",
        AchievementType.WEEK_STREAK to "Week Warrior",
        AchievementType.MONTH_ACTIVE to "Month Master",
        AchievementType.THOUSAND_XP to "XP Hunter",
        AchievementType.MASTER_DIFFICULTY to "Master Level",
        AchievementType.ALL_GAMES_PLAYED to "Game Collector",
        AchievementType.LEADERBOARD_TOP_10 to "Top 10",
        AchievementType.FLAWLESS_GAME to "Flawless"
    )
    
    private val achievementDescriptions = mapOf(
        AchievementType.FIRST_GAME to "Complete your first game",
        AchievementType.HUNDRED_CORRECT to "Get 100 correct answers",
        AchievementType.FAST_REACTOR to "Reaction time under 200ms",
        AchievementType.MEMORY_MASTER to "Score 90% in memory challenge",
        AchievementType.COLOR_EXPERT to "Perfect score in color detection",
        AchievementType.VISION_CHAMPION to "Reach vision score of 800",
        AchievementType.SHAPE_MASTER to "All shape games completed",
        AchievementType.PERFECT_ACCURACY to "100% accuracy in a game",
        AchievementType.SPEED_DEMON to "Complete game in under 30 seconds",
        AchievementType.WEEK_STREAK to "7-day play streak",
        AchievementType.MONTH_ACTIVE to "30-day play streak",
        AchievementType.THOUSAND_XP to "Earn 1000 XP points",
        AchievementType.MASTER_DIFFICULTY to "Complete master difficulty",
        AchievementType.ALL_GAMES_PLAYED to "Play all 10 games",
        AchievementType.LEADERBOARD_TOP_10 to "Reach top 10 global ranking",
        AchievementType.FLAWLESS_GAME to "Win without any mistakes"
    )
    
    override suspend fun unlockAchievement(userId: String, achievementType: AchievementType): Result<Unit> {
        return try {
            // Check if already unlocked
            if (achievementDao.isAchievementUnlocked(userId, achievementType.name) > 0) {
                return Result.success(Unit) // Already unlocked
            }
            
            val achievement = Achievement(
                achievementId = UUID.randomUUID().toString(),
                userId = userId,
                achievementType = achievementType,
                title = achievementTitles[achievementType] ?: "Achievement",
                description = achievementDescriptions[achievementType] ?: ""
            )
            
            // Save locally
            achievementDao.insertAchievement(AchievementMapper.toEntity(achievement))
            
            // Save remotely
            firestore.collection("achievements")
                .document(achievement.achievementId)
                .set(achievement)
                .await()
            
            Logger.i("Achievement unlocked: $achievementType for user $userId")
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to unlock achievement", e)
            Result.failure(DataException("Failed to unlock achievement: ${e.message}"))
        }
    }
    
    override suspend fun getUserAchievements(userId: String): Result<List<Achievement>> {
        return try {
            val achievements = achievementDao.getUserAchievements(userId)
            Result.success(AchievementMapper.toDomainList(achievements))
        } catch (e: Exception) {
            Logger.e("Failed to get user achievements", e)
            Result.failure(DataException("Failed to get user achievements: ${e.message}"))
        }
    }
    
    override fun getUserAchievementsFlow(userId: String): Flow<List<Achievement>> {
        return achievementDao.getUserAchievementsFlow(userId)
            .map { AchievementMapper.toDomainList(it) }
    }
    
    override suspend fun isAchievementUnlocked(userId: String, achievementType: AchievementType): Result<Boolean> {
        return try {
            val count = achievementDao.isAchievementUnlocked(userId, achievementType.name)
            Result.success(count > 0)
        } catch (e: Exception) {
            Logger.e("Failed to check achievement status", e)
            Result.failure(DataException("Failed to check achievement status: ${e.message}"))
        }
    }
    
    override suspend fun getAchievementProgress(userId: String, achievementType: AchievementType): Result<Int> {
        return try {
            // This would be implemented based on game-specific logic
            // For now, returning a placeholder
            Result.success(0)
        } catch (e: Exception) {
            Logger.e("Failed to get achievement progress", e)
            Result.failure(DataException("Failed to get achievement progress: ${e.message}"))
        }
    }
}
