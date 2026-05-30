package com.visionquest.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Room entity for Achievement
 */
@Entity(
    tableName = "achievements",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["uid"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class AchievementEntity(
    @PrimaryKey
    val achievementId: String,
    val userId: String,
    val achievementType: String, // Enum name
    val unlockedDate: Long = System.currentTimeMillis(),
    val title: String,
    val description: String,
    val icon: String = "",
    val syncedAt: Long = System.currentTimeMillis()
)
