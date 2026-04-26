package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.DataRepository
import com.example.qollanma.data.TopicSummary
import com.example.qollanma.ui.AppState
import com.example.qollanma.ui.theme.ArabicAccent
import com.example.qollanma.ui.theme.BlueAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText

@Composable
fun LessonsScreen(appState: AppState, onTopicClick: (String) -> Unit) {
    val context = LocalContext.current
    val topics: List<TopicSummary> = remember {
        runCatching { DataRepository(context).loadTopicsIndex().topics }.getOrDefault(emptyList())
    }
    val scale = appState.scalePercent / 100f

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(topics) { topic ->
            TopicCard(topic, scale) { onTopicClick(topic.file) }
        }
    }
}

@Composable
private fun TopicCard(topic: TopicSummary, scale: Float, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(BlueAccent),
                contentAlignment = Alignment.Center
            ) {
                Text(topic.id.toString(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(topic.title, fontSize = (16 * scale).sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                if (topic.arabic.isNotEmpty()) {
                    Text(
                        topic.arabic,
                        fontSize = (15 * scale).sp,
                        color = ArabicAccent,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (topic.description.isNotEmpty()) {
                    Text(topic.description, fontSize = (13 * scale).sp, color = MutedText)
                }
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = MutedText)
        }
    }
}
