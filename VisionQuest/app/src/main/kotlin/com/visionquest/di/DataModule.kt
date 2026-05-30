package com.visionquest.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.visionquest.data.local.VisionQuestDatabase
import com.visionquest.data.repository.AchievementRepository
import com.visionquest.data.repository.AuthRepository
import com.visionquest.data.repository.GameRepository
import com.visionquest.data.repository.LeaderboardRepository
import com.visionquest.data.repository.UserRepository
import com.visionquest.domain.repository.IAchievementRepository
import com.visionquest.domain.repository.IAuthRepository
import com.visionquest.domain.repository.IGameRepository
import com.visionquest.domain.repository.ILeaderboardRepository
import com.visionquest.domain.repository.IUserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for data layer dependencies
 */
@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    
    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth,
        firestore: FirebaseFirestore,
        database: VisionQuestDatabase
    ): IAuthRepository {
        return AuthRepository(firebaseAuth, firestore, database.userDao())
    }
    
    @Provides
    @Singleton
    fun provideUserRepository(
        database: VisionQuestDatabase,
        firestore: FirebaseFirestore
    ): IUserRepository {
        return UserRepository(database.userDao(), firestore)
    }
    
    @Provides
    @Singleton
    fun provideGameRepository(
        database: VisionQuestDatabase,
        firestore: FirebaseFirestore
    ): IGameRepository {
        return GameRepository(database.gameSessionDao(), firestore)
    }
    
    @Provides
    @Singleton
    fun provideAchievementRepository(
        database: VisionQuestDatabase,
        firestore: FirebaseFirestore
    ): IAchievementRepository {
        return AchievementRepository(database.achievementDao(), firestore)
    }
    
    @Provides
    @Singleton
    fun provideLeaderboardRepository(
        firestore: FirebaseFirestore
    ): ILeaderboardRepository {
        return LeaderboardRepository(firestore)
    }
}
