package com.example.moviesearch.core.ui.components
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
@Composable
fun ShimmerBlock(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "shimmer")
  val x by transition.animateFloat(0f, 1000f, infiniteRepeatable(tween(1200, easing = LinearEasing)), label = "x")
  val base = MaterialTheme.colorScheme.surfaceVariant
  val highlight = MaterialTheme.colorScheme.surface
  val brush = Brush.linearGradient(listOf(base, highlight, base), start = Offset(x - 300f, 0f), end = Offset(x, 0f))
  Box(modifier.clip(RoundedCornerShape(16.dp)).background(brush))
}
@Composable
fun MovieListSkeleton() {
  Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
    repeat(6) {
      Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ShimmerBlock(Modifier.size(72.dp))
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
          ShimmerBlock(Modifier.height(18.dp).fillMaxWidth(0.7f))
          ShimmerBlock(Modifier.height(14.dp).fillMaxWidth(0.5f))
          ShimmerBlock(Modifier.height(12.dp).fillMaxWidth(0.9f))
        }
      }
    }
  }
}
