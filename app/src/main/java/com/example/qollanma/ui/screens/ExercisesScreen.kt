package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.DataRepository
import com.example.qollanma.data.ExerciseCategory
import com.example.qollanma.ui.AppState
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText

@Composable
fun ExercisesScreen(appState: AppState, onCategoryClick: (String) -> Unit) {
    val context = LocalContext.current
    val categories: List<ExerciseCategory> = remember {
        runCatching { DataRepository(context).loadExercisesIndex().categories }.getOrDefault(emptyList())
    }
    val scale = appState.scalePercent / 100f

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(categories) { cat ->
            CategoryCard(cat, scale) { onCategoryClick(cat.id) }
        }
    }
}

private fun parseColor(hex: String): Color =
    runCatching { Color(android.graphics.Color.parseColor(hex)) }.getOrDefault(Color(0xFF1E88E5))

private fun iconFor(name: String): ImageVector = when (name) {
    "headphones" -> Icons.Filled.Headphones
    "book"       -> Icons.AutoMirrored.Filled.MenuBook
    "globe"      -> Icons.Filled.Public
    "abc"        -> Icons.Filled.Abc
    else         -> Icons.Filled.Public
}

@Composable
private fun CategoryCard(cat: ExerciseCategory, scale: Float, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(44.dp).clip(CircleShape).background(parseColor(cat.color)),
                contentAlignment = Alignment.Center
            ) {
                Icon(iconFor(cat.icon), contentDescription = null, tint = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(cat.title, fontSize = (16 * scale).sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                Text("${cat.count} ta mashq", fontSize = (13 * scale).sp, color = MutedText)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = MutedText)
        }
    }
}
