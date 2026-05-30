package com.visionquest.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.core.util.Logger
import com.visionquest.data.local.dao.UserDao
import com.visionquest.data.mapper.UserMapper
import com.visionquest.domain.entity.User
import com.visionquest.domain.exception.AuthenticationException
import com.visionquest.domain.exception.NetworkException
import com.visionquest.domain.repository.IAuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Implementation of IAuthRepository
 */
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val userDao: UserDao
) : IAuthRepository {
    
    override suspend fun signInWithGoogle(idToken: String): Result<User> {
        return try {
            // Sign in to Firebase with Google token
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val authResult = firebaseAuth.signInWithCredential(credential).await()
            
            val firebaseUser = authResult.user
                ?: return Result.failure(AuthenticationException("User not found after sign-in"))
            
            // Create or update user profile
            val user = User(
                uid = firebaseUser.uid,
                name = firebaseUser.displayName ?: "User",
                email = firebaseUser.email ?: "",
                avatarUrl = firebaseUser.photoUrl?.toString() ?: "",
                registrationDate = System.currentTimeMillis(),
                lastLogin = System.currentTimeMillis()
            )
            
            // Save to Firestore
            firestore.collection("users")
                .document(user.uid)
                .set(user)
                .await()
            
            // Save to local database
            userDao.insertUser(UserMapper.toEntity(user))
            
            Logger.i("User signed in: ${user.uid}")
            Result.success(user)
        } catch (e: Exception) {
            Logger.e("Sign-in failed", e)
            Result.failure(AuthenticationException("Sign-in failed: ${e.message}"))
        }
    }
    
    override suspend fun signOut(): Result<Unit> {
        return try {
            firebaseAuth.signOut()
            userDao.clearAllUsers()
            Logger.i("User signed out")
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Sign-out failed", e)
            Result.failure(AuthenticationException("Sign-out failed: ${e.message}"))
        }
    }
    
    override fun isAuthenticated(): Flow<Boolean> = flow {
        try {
            val currentUser = firebaseAuth.currentUser
            emit(currentUser != null)
        } catch (e: Exception) {
            Logger.e("Auth check failed", e)
            emit(false)
        }
    }
    
    override fun getCurrentUser(): Flow<User?> = flow {
        try {
            val firebaseUser = firebaseAuth.currentUser
            if (firebaseUser != null) {
                // Try to get from local database first
                val localUser = userDao.getUserById(firebaseUser.uid)
                if (localUser != null) {
                    emit(UserMapper.toDomain(localUser))
                } else {
                    // Fetch from Firestore
                    val userDoc = firestore.collection("users")
                        .document(firebaseUser.uid)
                        .get()
                        .await()
                    
                    if (userDoc.exists()) {
                        val user = userDoc.toObject(User::class.java)
                        if (user != null) {
                            userDao.insertUser(UserMapper.toEntity(user))
                            emit(user)
                        } else {
                            emit(null)
                        }
                    } else {
                        emit(null)
                    }
                }
            } else {
                emit(null)
            }
        } catch (e: Exception) {
            Logger.e("Failed to get current user", e)
            emit(null)
        }
    }
    
    override suspend fun deleteAccount(): Result<Unit> {
        return try {
            val userId = firebaseAuth.currentUser?.uid
                ?: return Result.failure(AuthenticationException("No user logged in"))
            
            // Delete from Firestore
            firestore.collection("users").document(userId).delete().await()
            
            // Delete local data
            userDao.deleteUser(userDao.getUserById(userId) ?: return Result.success(Unit))
            
            // Delete Firebase user
            firebaseAuth.currentUser?.delete()?.await()
            
            Logger.i("User account deleted: $userId")
            Result.success(Unit)
        } catch (e: Exception) {
            Logger.e("Delete account failed", e)
            Result.failure(NetworkException("Delete account failed: ${e.message}"))
        }
    }
}
