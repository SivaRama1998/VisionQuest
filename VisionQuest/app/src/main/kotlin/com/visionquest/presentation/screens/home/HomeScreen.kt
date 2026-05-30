package com.visionquest.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.visionquest.domain.entity.GameType
import com.visionquest.presentation.theme.BackgroundLight
import com.visionquest.presentation.theme.GradientBluePurple
import com.visionquest.presentation.theme.GradientOrange
import com.visionquest.presentation.theme.NeonBlue
import com.visionquest.presentation.theme.NeonPink

/**
 * Home Screen - Main navigation and user dashboard
 */
@Composable
fun HomeScreen(
    onNavigateToGame: (GameType) -> Unit,
    onLogout: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
        ) {
            // Header
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(GradientBluePurple, GradientOrange)
                            )
                        )
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "VisionQuest",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = NeonBlue
                        )
                        Text(
                            text = "Vision Score: 750 / 1000",
                            fontSize = 16.sp,
                            color = NeonPink,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
            
            // Games Grid
            items(GameType.values().size) { index ->
                GameCard(
                    gameType = GameType.values()[index],
                    onGameSelect = { onNavigateToGame(it) }
                )
            }
            
            // Logout Button
            item {
                Button(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Logout")
                }
            }
        }
    }
}

@Composable
fun GameCard(gameType: GameType, onGameSelect: (GameType) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = gameType.toString().replace("_", " "),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = { onGameSelect(gameType) },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 8.dp)
            ) {
                Text("Play")
            }
        }
    }
}
