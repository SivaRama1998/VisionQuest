package com.visionquest.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.visionquest.data.local.entity.DailyChallengeEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for DailyChallenge entity
 */
@Dao
interface DailyChallengeDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: DailyChallengeEntity)
    
    @Update
    suspend fun updateChallenge(challenge: DailyChallengeEntity)
    
    @Delete
    suspend fun deleteChallenge(challenge: DailyChallengeEntity)
    
    @Query("SELECT * FROM daily_challenges WHERE challengeId = :challengeId LIMIT 1")
    suspend fun getChallengeById(challengeId: String): DailyChallengeEntity?
    
    @Query("SELECT * FROM daily_challenges WHERE userId = :userId AND date(date/1000, 'unixepoch') = date('now') LIMIT 1")
    suspend fun getTodayChallenge(userId: String): DailyChallengeEntity?
    
    @Query("SELECT * FROM daily_challenges WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    suspend fun getUserChallenges(userId: String, limit: Int): List<DailyChallengeEntity>
    
    @Query("SELECT * FROM daily_challenges WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    fun getUserChallengesFlow(userId: String, limit: Int): Flow<List<DailyChallengeEntity>>
    
    @Query("SELECT COUNT(*) FROM daily_challenges WHERE userId = :userId AND completed = 1 AND date(date/1000, 'unixepoch') = date('now')")
    suspend fun getTodayCompletedCount(userId: String): Int
    
    @Query("UPDATE daily_challenges SET completed = 1 WHERE challengeId = :challengeId")
    suspend fun completeChallenge(challengeId: String)
    
    @Query("DELETE FROM daily_challenges WHERE challengeId = :challengeId")
    suspend fun deleteById(challengeId: String)
    
    @Query("DELETE FROM daily_challenges WHERE userId = :userId")
    suspend fun deleteUserChallenges(userId: String)
    
    @Query("DELETE FROM daily_challenges")
    suspend fun clearAllChallenges()
}
