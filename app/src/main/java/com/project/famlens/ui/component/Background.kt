package com.project.famlens.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width

@Composable
fun Background (
    content: @Composable () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize().background(
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFFF6FBF5),
                    Color(0xFFEAF4EA),
                    Color(0xFFFDFEFE)
                ),
                start = Offset.Zero,
                end = Offset.Infinite
            )
        )
    ) {
        Box(
            modifier = Modifier
                .size(180.dp)
                .offset(x = 260.dp, y = (-60).dp)
                .clip(CircleShape)
                .background(Color(0xFF3F8E5A).copy(alpha = 0.12f))
        )

        Box(
            modifier = Modifier
                .size(150.dp)
                .offset(x = (-70).dp, y = 560.dp)
                .clip(CircleShape)
                .background(Color(0xFF2E7D32).copy(alpha = 0.08f))
        )

        content()
    }
}