package com.visionquest.data.mapper

import com.visionquest.data.local.entity.UserEntity
import com.visionquest.domain.entity.User

/**
 * Mapper for User entity conversions
 */
object UserMapper {
    
    fun toEntity(user: User): UserEntity {
        return UserEntity(
            uid = user.uid,
            name = user.name,
            email = user.email,
            avatarUrl = user.avatarUrl,
            visionScore = user.visionScore,
            currentLevel = user.currentLevel,
            totalPlayTime = user.totalPlayTime,
            xpPoints = user.xpPoints,
            registrationDate = user.registrationDate,
            lastLogin = user.lastLogin,
            isDarkModeEnabled = user.isDarkModeEnabled,
            isSoundEnabled = user.isSoundEnabled,
            isMusicEnabled = user.isMusicEnabled,
            notificationsEnabled = user.notificationsEnabled,
            syncedAt = System.currentTimeMillis()
        )
    }
    
    fun toDomain(entity: UserEntity): User {
        return User(
            uid = entity.uid,
            name = entity.name,
            email = entity.email,
            avatarUrl = entity.avatarUrl,
            visionScore = entity.visionScore,
            currentLevel = entity.currentLevel,
            totalPlayTime = entity.totalPlayTime,
            xpPoints = entity.xpPoints,
            registrationDate = entity.registrationDate,
            lastLogin = entity.lastLogin,
            isDarkModeEnabled = entity.isDarkModeEnabled,
            isSoundEnabled = entity.isSoundEnabled,
            isMusicEnabled = entity.isMusicEnabled,
            notificationsEnabled = entity.notificationsEnabled
        )
    }
    
    fun toEntityList(users: List<User>): List<UserEntity> {
        return users.map { toEntity(it) }
    }
    
    fun toDomainList(entities: List<UserEntity>): List<User> {
        return entities.map { toDomain(it) }
    }
}
