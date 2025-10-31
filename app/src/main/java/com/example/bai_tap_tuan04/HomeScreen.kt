package com.example.bai_tap_tuan04

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.bai_tap_tuan04.ui.theme.Bai_Tap_Tuan04Theme

@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Chào mừng bạn đến với UTH SmartTasks!",
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun PreviewHomeScreen() {
    Bai_Tap_Tuan04Theme {
        HomeScreen()
    }
}