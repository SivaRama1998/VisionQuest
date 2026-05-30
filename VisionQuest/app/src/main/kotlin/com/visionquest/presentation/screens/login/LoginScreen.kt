package com.visionquest.presentation.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.visionquest.presentation.theme.GradientBluePurple
import com.visionquest.presentation.theme.GradientOrange
import com.visionquest.presentation.theme.NeonBlue
import com.visionquest.presentation.theme.NeonPink

/**
 * Login Screen with Google Sign-In
 */
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    val isLoading = remember { mutableStateOf(false) }
    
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
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome to VisionQuest",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = NeonBlue
            )
            
            Text(
                text = "Test and Improve Your Vision",
                fontSize = 16.sp,
                color = NeonPink,
                modifier = Modifier.padding(top = 8.dp)
            )
            
            if (isLoading.value) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(top = 48.dp),
                    color = NeonBlue
                )
            } else {
                Button(
                    onClick = {
                        isLoading.value = true
                        // TODO: Implement Google Sign-In
                        // For now, simulate login after delay
                        kotlinx.coroutines.GlobalScope.launch {
                            kotlinx.coroutines.delay(1500)
                            onLoginSuccess()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 48.dp)
                ) {
                    Text("Sign in with Google", fontSize = 16.sp)
                }
            }
        }
    }
}
