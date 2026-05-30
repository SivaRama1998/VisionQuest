package com.visionquest.data.mapper

import com.visionquest.data.local.entity.GameSessionEntity
import com.visionquest.domain.entity.GameDifficulty
import com.visionquest.domain.entity.GameSession
import com.visionquest.domain.entity.GameType

/**
 * Mapper for GameSession entity conversions
 */
object GameSessionMapper {
    
    fun toEntity(session: GameSession): GameSessionEntity {
        return GameSessionEntity(
            sessionId = session.sessionId,
            userId = session.userId,
            gameType = session.gameType.name,
            difficulty = session.difficulty.name,
            score = session.score,
            accuracy = session.accuracy,
            duration = session.duration,
            date = session.date,
            mistakes = session.mistakes,
            reactionTime = session.reactionTime,
            attempts = session.attempts,
            isCompleted = session.isCompleted,
            syncedAt = System.currentTimeMillis()
        )
    }
    
    fun toDomain(entity: GameSessionEntity): GameSession {
        return GameSession(
            sessionId = entity.sessionId,
            userId = entity.userId,
            gameType = GameType.valueOf(entity.gameType),
            difficulty = GameDifficulty.valueOf(entity.difficulty),
            score = entity.score,
            accuracy = entity.accuracy,
            duration = entity.duration,
            date = entity.date,
            mistakes = entity.mistakes,
            reactionTime = entity.reactionTime,
            attempts = entity.attempts,
            isCompleted = entity.isCompleted
        )
    }
    
    fun toEntityList(sessions: List<GameSession>): List<GameSessionEntity> {
        return sessions.map { toEntity(it) }
    }
    
    fun toDomainList(entities: List<GameSessionEntity>): List<GameSession> {
        return entities.map { toDomain(it) }
    }
}
