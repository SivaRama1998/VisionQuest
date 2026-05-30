package com.visionquest.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.core.util.Logger
import com.visionquest.data.local.dao.UserDao
import com.visionquest.data.mapper.UserMapper
import com.visionquest.domain.entity.User
import com.visionquest.domain.exception.DataException
import com.visionquest.domain.exception.NetworkException
import com.visionquest.domain.repository.IUserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Implementation of IUserRepository
 */
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val firestore: FirebaseFirestore
) : IUserRepository {
    
    override suspend fun getUserProfile(userId: String): Result<User> {
        return try {
            // Try local first
            val localUser = userDao.getUserById(userId)
            if (localUser != null) {
                return Result.success(UserMapper.toDomain(localUser))
            }
            
            // Fetch from Firestore
            val doc = firestore.collection("users")
                .document(userId)
                .get()
                .await()
            
            if (doc.exists()) {
                val user = doc.toObject(User::class.java)
                if (user != null) {
                    userDao.insertUser(UserMapper.toEntity(user))
                    Result.success(user)
                } else {
                    Result.failure(DataException("User data is null"))
                }
            } else {
                Result.failure(DataException("User not found"))
            }
        } catch (e: Exception) {
            Logger.e("Failed to get user profile", e)
            Result.failure(NetworkException("Failed to get user profile: ${e.message}"))
        }
    }
    
    override suspend fun updateUserProfile(user: User): Result<Unit> {
        return try {
            // Update local
            userDao.updateUser(UserMapper.toEntity(user))
            
            // Update remote
            firestore.collection("users")
                .document(user.uid)
                .set(user)
                .await()
            
            Logger.i("User profile updated: ${user.uid}")
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to update user profile", e)
            Result.failure(NetworkException("Failed to update user profile: ${e.message}"))
        }
    }
    
    override suspend fun updateVisionScore(userId: String, score: Int): Result<Unit> {
        return try {
            userDao.updateVisionScore(userId, score)
            firestore.collection("users")
                .document(userId)
                .update("visionScore", score)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to update vision score", e)
            Result.failure(DataException("Failed to update vision score: ${e.message}"))
        }
    }
    
    override suspend fun updateLevel(userId: String, level: Int): Result<Unit> {
        return try {
            userDao.updateLevel(userId, level)
            firestore.collection("users")
                .document(userId)
                .update("currentLevel", level)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to update level", e)
            Result.failure(DataException("Failed to update level: ${e.message}"))
        }
    }
    
    override suspend fun addXPPoints(userId: String, points: Int): Result<Unit> {
        return try {
            userDao.addXPPoints(userId, points)
            firestore.collection("users")
                .document(userId)
                .update("xpPoints", com.google.firebase.firestore.FieldValue.increment(points.toLong()))
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to add XP points", e)
            Result.failure(DataException("Failed to add XP points: ${e.message}"))
        }
    }
    
    override suspend fun updatePlayTime(userId: String, additionalTime: Long): Result<Unit> {
        return try {
            userDao.updatePlayTime(userId, additionalTime)
            firestore.collection("users")
                .document(userId)
                .update("totalPlayTime", com.google.firebase.firestore.FieldValue.increment(additionalTime))
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to update play time", e)
            Result.failure(DataException("Failed to update play time: ${e.message}"))
        }
    }
    
    override fun getCurrentUserFlow(): Flow<User?> {
        return userDao.getCurrentUserFlow().map { entity ->
            entity?.let { UserMapper.toDomain(it) }
        }
    }
    
    override suspend fun saveUserLocally(user: User): Result<Unit> {
        return try {
            userDao.insertUser(UserMapper.toEntity(user))
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Failed to save user locally", e)
            Result.failure(DataException("Failed to save user locally: ${e.message}"))
        }
    }
}
