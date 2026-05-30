package com.visionquest.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Room entity for Daily Challenge
 */
@Entity(
    tableName = "daily_challenges",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["uid"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DailyChallengeEntity(
    @PrimaryKey
    val challengeId: String,
    val userId: String,
    val gameType: String, // Enum name
    val targetScore: Int,
    val completed: Boolean = false,
    val date: Long = System.currentTimeMillis(),
    val reward: Int = 100,
    val syncedAt: Long = System.currentTimeMillis()
)
