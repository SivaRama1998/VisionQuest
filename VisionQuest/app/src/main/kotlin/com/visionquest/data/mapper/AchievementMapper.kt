package com.visionquest.data.mapper

import com.visionquest.data.local.entity.AchievementEntity
import com.visionquest.domain.entity.Achievement
import com.visionquest.domain.entity.AchievementType

/**
 * Mapper for Achievement entity conversions
 */
object AchievementMapper {
    
    fun toEntity(achievement: Achievement): AchievementEntity {
        return AchievementEntity(
            achievementId = achievement.achievementId,
            userId = achievement.userId,
            achievementType = achievement.achievementType.name,
            unlockedDate = achievement.unlockedDate,
            title = achievement.title,
            description = achievement.description,
            icon = achievement.icon,
            syncedAt = System.currentTimeMillis()
        )
    }
    
    fun toDomain(entity: AchievementEntity): Achievement {
        return Achievement(
            achievementId = entity.achievementId,
            userId = entity.userId,
            achievementType = AchievementType.valueOf(entity.achievementType),
            unlockedDate = entity.unlockedDate,
            title = entity.title,
            description = entity.description,
            icon = entity.icon
        )
    }
    
    fun toEntityList(achievements: List<Achievement>): List<AchievementEntity> {
        return achievements.map { toEntity(it) }
    }
    
    fun toDomainList(entities: List<AchievementEntity>): List<Achievement> {
        return entities.map { toDomain(it) }
    }
}
