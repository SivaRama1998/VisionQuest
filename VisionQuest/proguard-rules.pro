# Proguard rules for VisionQuest

# Firebase
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# Hilt
-keep class dagger.hilt.** { *; }
-keep @dagger.hilt.android.HiltAndroidApp class * { *; }
-keep class **_HiltModules { *; }
-keep class **_Factory { *; }
-keep class **_Binding { *; }

# Jetpack Compose
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Room Database
-keep class androidx.room.** { *; }
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao class * { *; }
-dontwarn androidx.room.**

# Coroutines
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Kotlin
-keep class kotlin.** { *; }
-keep class kotlin.jvm.** { *; }
-dontwarn kotlin.**

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
-keep class okio.** { *; }

# GSON
-keep class com.google.gson.** { *; }
-keep class * extends com.google.gson.TypeAdapter
-dontwarn sun.misc.**
-dontwarn com.google.gson.stream.**

# DataStore
-keep class androidx.datastore.** { *; }

# Keep enums
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep R classes
-keepclassmembers class **.R$* {
    public static <fields>;
}

# Preserve line numbers for crash reporting
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Application Classes (keep entry points)
-keep class com.visionquest.VisionQuestApp { *; }
-keep class com.visionquest.MainActivity { *; }
-keep class com.visionquest.di.** { *; }

# ViewModels
-keep class * extends androidx.lifecycle.ViewModel { *; }
-keep class * extends androidx.lifecycle.AndroidViewModel { *; }

# Entity Classes
-keep class com.visionquest.domain.entity.** { *; }
-keep class com.visionquest.data.local.entity.** { *; }

# Custom annotations
-keep @interface * { *; }
