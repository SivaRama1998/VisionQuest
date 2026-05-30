package com.visionquest.domain.repository

import com.visionquest.domain.entity.User
import kotlinx.coroutines.flow.Flow

/**
 * Authentication repository interface
 */
interface IAuthRepository {
    
    /**
     * Sign in with Google
     */
    suspend fun signInWithGoogle(idToken: String): Result<User>
    
    /**
     * Sign out current user
     */
    suspend fun signOut(): Result<Unit>
    
    /**
     * Check if user is authenticated
     */
    fun isAuthenticated(): Flow<Boolean>
    
    /**
     * Get current user
     */
    fun getCurrentUser(): Flow<User?>
    
    /**
     * Delete user account
     */
    suspend fun deleteAccount(): Result<Unit>
}
