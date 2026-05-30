package com.visionquest.data.local.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.visionquest.data.local.VisionQuestDatabase
import com.visionquest.data.local.entity.UserEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

/**
 * Integration tests for UserDao
 */
@RunWith(AndroidJUnit4::class)
class UserDaoTest {
    
    private lateinit var database: VisionQuestDatabase
    private lateinit var userDao: UserDao
    
    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            VisionQuestDatabase::class.java
        ).build()
        
        userDao = database.userDao()
    }
    
    @After
    fun tearDown() {
        database.close()
    }
    
    @Test
    fun testInsertAndRetrieveUser() = runTest {
        val user = UserEntity(
            uid = "test_user",
            name = "Test User",
            email = "test@example.com"
        )
        
        userDao.insertUser(user)
        val retrieved = userDao.getUserById("test_user")
        
        assertNotNull(retrieved)
        assertEquals(retrieved.name, "Test User")
    }
    
    @Test
    fun testUpdateVisionScore() = runTest {
        val user = UserEntity(
            uid = "test_user",
            name = "Test User",
            email = "test@example.com",
            visionScore = 100
        )
        
        userDao.insertUser(user)
        userDao.updateVisionScore("test_user", 500)
        
        val updated = userDao.getUserById("test_user")
        assertEquals(updated?.visionScore, 500)
    }
    
    @Test
    fun testAddXPPoints() = runTest {
        val user = UserEntity(
            uid = "test_user",
            name = "Test User",
            email = "test@example.com",
            xpPoints = 100
        )
        
        userDao.insertUser(user)
        userDao.addXPPoints("test_user", 50)
        
        val updated = userDao.getUserById("test_user")
        assertEquals(updated?.xpPoints, 150)
    }
}
