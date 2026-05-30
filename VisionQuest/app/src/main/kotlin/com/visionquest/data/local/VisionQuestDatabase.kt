package com.visionquest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.visionquest.data.local.dao.AchievementDao
import com.visionquest.data.local.dao.DailyChallengeDao
import com.visionquest.data.local.dao.GameSessionDao
import com.visionquest.data.local.dao.UserDao
import com.visionquest.data.local.entity.AchievementEntity
import com.visionquest.data.local.entity.DailyChallengeEntity
import com.visionquest.data.local.entity.GameSessionEntity
import com.visionquest.data.local.entity.UserEntity

/**
 * Room database for VisionQuest
 */
@Database(
    entities = [
        UserEntity::class,
        GameSessionEntity::class,
        AchievementEntity::class,
        DailyChallengeEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class VisionQuestDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun gameSessionDao(): GameSessionDao
    abstract fun achievementDao(): AchievementDao
    abstract fun dailyChallengeDao(): DailyChallengeDao
}
