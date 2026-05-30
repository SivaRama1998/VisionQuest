package com.visionquest.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.visionquest.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for User entity
 */
@Dao
interface UserDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)
    
    @Update
    suspend fun updateUser(user: UserEntity)
    
    @Delete
    suspend fun deleteUser(user: UserEntity)
    
    @Query("SELECT * FROM users WHERE uid = :userId LIMIT 1")
    suspend fun getUserById(userId: String): UserEntity?
    
    @Query("SELECT * FROM users WHERE uid = :userId LIMIT 1")
    fun getUserByIdFlow(userId: String): Flow<UserEntity?>
    
    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getCurrentUser(): UserEntity?
    
    @Query("SELECT * FROM users LIMIT 1")
    fun getCurrentUserFlow(): Flow<UserEntity?>
    
    @Query("UPDATE users SET visionScore = :score WHERE uid = :userId")
    suspend fun updateVisionScore(userId: String, score: Int)
    
    @Query("UPDATE users SET currentLevel = :level WHERE uid = :userId")
    suspend fun updateLevel(userId: String, level: Int)
    
    @Query("UPDATE users SET xpPoints = xpPoints + :points WHERE uid = :userId")
    suspend fun addXPPoints(userId: String, points: Int)
    
    @Query("UPDATE users SET totalPlayTime = totalPlayTime + :additionalTime WHERE uid = :userId")
    suspend fun updatePlayTime(userId: String, additionalTime: Long)
    
    @Query("UPDATE users SET lastLogin = :timestamp WHERE uid = :userId")
    suspend fun updateLastLogin(userId: String, timestamp: Long)
    
    @Query("DELETE FROM users")
    suspend fun clearAllUsers()
    
    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int
}
