package com.visionquest.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Room entity for GameSession
 */
@Entity(
    tableName = "game_sessions",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["uid"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class GameSessionEntity(
    @PrimaryKey
    val sessionId: String,
    val userId: String,
    val gameType: String, // Enum name
    val difficulty: String, // Enum name
    val score: Int,
    val accuracy: Double,
    val duration: Long,
    val date: Long = System.currentTimeMillis(),
    val mistakes: Int = 0,
    val reactionTime: Int = 0,
    val attempts: Int = 1,
    val isCompleted: Boolean = true,
    val syncedAt: Long = System.currentTimeMillis()
)
