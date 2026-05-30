package com.visionquest.presentation.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.visionquest.presentation.theme.GradientBluePurple
import com.visionquest.presentation.theme.GradientOrange
import com.visionquest.presentation.theme.NeonBlue
import com.visionquest.presentation.theme.NeonPink

/**
 * Splash Screen with animated branding
 */
@Composable
fun SplashScreen(onSplashComplete: () -> Unit) {
    val scale = remember { Animatable(0.5f) }
    
    LaunchedEffect(Unit) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1500)
        )
        kotlinx.coroutines.delay(500)
        onSplashComplete()
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(GradientBluePurple, GradientOrange)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.scale(scale.value)
        ) {
            Text(
                text = "VisionQuest",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                color = NeonBlue,
                modifier = Modifier
            )
            Text(
                text = "Eye Power Testing & Vision Training",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = NeonPink,
                modifier = Modifier
            )
        }
    }
}
