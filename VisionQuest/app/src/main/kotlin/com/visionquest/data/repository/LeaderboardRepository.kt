package com.visionquest.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.core.util.Logger
import com.visionquest.domain.entity.GameStatistics
import com.visionquest.domain.exception.NetworkException
import com.visionquest.domain.repository.ILeaderboardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Implementation of ILeaderboardRepository
 */
class LeaderboardRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : ILeaderboardRepository {
    
    override suspend fun getGlobalLeaderboard(limit: Int): Result<List<GameStatistics>> {
        return try {
            val leaderboard = firestore.collection("leaderboards")
                .document("global")
                .collection("rankings")
                .orderBy("visionScore", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(limit.toLong())
                .get()
                .await()
            
            val entries = leaderboard.documents.mapIndexed { index, doc ->
                GameStatistics(
                    userId = doc.getString("userId") ?: "",
                    userName = doc.getString("userName") ?: "",
                    userAvatar = doc.getString("userAvatar") ?: "",
                    visionScore = doc.getLong("visionScore")?.toInt() ?: 0,
                    rank = index + 1,
                    totalGamesPlayed = doc.getLong("totalGamesPlayed")?.toInt() ?: 0,
                    averageAccuracy = doc.getDouble("averageAccuracy") ?: 0.0,
                    totalXP = doc.getLong("totalXP")?.toInt() ?: 0
                )
            }
            
            Result.success(entries)
        } catch (e: Exception) {
            Logger.e("Failed to get global leaderboard", e)
            Result.failure(NetworkException("Failed to get global leaderboard: ${e.message}"))
        }
    }
    
    override fun getGlobalLeaderboardFlow(): Flow<List<GameStatistics>> = flow {
        try {
            val leaderboard = firestore.collection("leaderboards")
                .document("global")
                .collection("rankings")
                .orderBy("visionScore", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(100)
                .get()
                .await()
            
            val entries = leaderboard.documents.mapIndexed { index, doc ->
                GameStatistics(
                    userId = doc.getString("userId") ?: "",
                    userName = doc.getString("userName") ?: "",
                    userAvatar = doc.getString("userAvatar") ?: "",
                    visionScore = doc.getLong("visionScore")?.toInt() ?: 0,
                    rank = index + 1,
                    totalGamesPlayed = doc.getLong("totalGamesPlayed")?.toInt() ?: 0,
                    averageAccuracy = doc.getDouble("averageAccuracy") ?: 0.0,
                    totalXP = doc.getLong("totalXP")?.toInt() ?: 0
                )
            }
            
            emit(entries)
        } catch (e: Exception) {
            Logger.e("Failed to get global leaderboard flow", e)
            emit(emptyList())
        }
    }
    
    override suspend fun getFriendsLeaderboard(userId: String): Result<List<GameStatistics>> {
        return try {
            // Placeholder implementation
            // Real implementation would fetch friends' data
            Result.success(emptyList())
        } catch (e: Exception) {
            Logger.e("Failed to get friends leaderboard", e)
            Result.failure(NetworkException("Failed to get friends leaderboard: ${e.message}"))
        }
    }
    
    override suspend fun getUserRank(userId: String): Result<Int> {
        return try {
            val leaderboard = firestore.collection("leaderboards")
                .document("global")
                .collection("rankings")
                .orderBy("visionScore", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            
            val rank = leaderboard.documents.indexOfFirst {
                it.getString("userId") == userId
            } + 1
            
            Result.success(if (rank == 0) -1 else rank)
        } catch (e: Exception) {
            Logger.e("Failed to get user rank", e)
            Result.failure(NetworkException("Failed to get user rank: ${e.message}"))
        }
    }
    
    override suspend fun updateLeaderboardEntry(userId: String): Result<Unit> {
        return try {
            // This would be called after game completion to update leaderboard
            // Implementation would fetch user stats and update Firestore
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to update leaderboard entry", e)
            Result.failure(NetworkException("Failed to update leaderboard entry: ${e.message}"))
        }
    }
}
