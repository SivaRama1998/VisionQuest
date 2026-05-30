package com.visionquest

import android.app.Application
import com.google.firebase.Firebase
import com.google.firebase.analytics.analytics
import com.google.firebase.crashlytics.crashlytics
import com.visionquest.core.util.Logger
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for VisionQuest
 */
@HiltAndroidApp
class VisionQuestApp : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize Firebase
        initializeFirebase()
        
        Logger.i("VisionQuestApp initialized")
    }
    
    private fun initializeFirebase() {
        // Enable Crashlytics collection
        Firebase.crashlytics.setCrashlyticsCollectionEnabled(true)
        
        // Enable Analytics
        Firebase.analytics.setAnalyticsCollectionEnabled(true)
    }
}
