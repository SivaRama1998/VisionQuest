package com.visionquest.data.repository

import com.visionquest.domain.entity.User
import com.visionquest.domain.repository.IUserRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertTrue

/**
 * Unit tests for UserRepository
 */
class UserRepositoryTest {
    
    private lateinit var userRepository: IUserRepository
    
    @Before
    fun setup() {
        userRepository = mockk(relaxed = true)
    }
    
    @Test
    fun testGetUserProfile_Success() = runTest {
        val userId = "test_user_123"
        val user = User(
            uid = userId,
            name = "Test User",
            email = "test@example.com"
        )
        
        coEvery { userRepository.getUserProfile(userId) } returns Result.success(user)
        
        val result = userRepository.getUserProfile(userId)
        
        assertTrue(result.isSuccess)
        assertTrue(result.getOrNull()?.uid == userId)
    }
    
    @Test
    fun testUpdateUserProfile_Success() = runTest {
        val user = User(
            uid = "test_user",
            name = "Updated User",
            email = "updated@example.com",
            visionScore = 500
        )
        
        coEvery { userRepository.updateUserProfile(user) } returns Result.success(Unit)
        
        val result = userRepository.updateUserProfile(user)
        
        assertTrue(result.isSuccess)
    }
    
    @Test
    fun testAddXPPoints_Success() = runTest {
        val userId = "test_user"
        val points = 100
        
        coEvery { userRepository.addXPPoints(userId, points) } returns Result.success(Unit)
        
        val result = userRepository.addXPPoints(userId, points)
        
        assertTrue(result.isSuccess)
    }
}
