package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.audio.AudioPlayer
import com.example.qollanma.data.AudioLesson
import com.example.qollanma.data.DataRepository
import com.example.qollanma.ui.AppState
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText
import com.example.qollanma.ui.theme.OrangeAccent

@Composable
fun AudioTabScreen(appState: AppState) {
    val context = LocalContext.current
    val lessons: List<AudioLesson> = remember {
        runCatching { DataRepository(context).loadAudioIndex().lessons }.getOrDefault(emptyList())
    }
    val scale = appState.scalePercent / 100f
    val player = remember { AudioPlayer(context) }
    var currentlyPlaying by remember { mutableIntStateOf(-1) }

    DisposableEffect(Unit) {
        onDispose { player.stop() }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(lessons) { lesson ->
            AudioRow(
                lesson = lesson,
                scale = scale,
                isPlaying = currentlyPlaying == lesson.id,
                onPlay = {
                    if (currentlyPlaying == lesson.id) {
                        player.stop()
                        currentlyPlaying = -1
                    } else {
                        currentlyPlaying = lesson.id
                        player.play(lesson.file) { currentlyPlaying = -1 }
                    }
                }
            )
        }
    }
}

@Composable
private fun AudioRow(lesson: AudioLesson, scale: Float, isPlaying: Boolean, onPlay: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(OrangeAccent)
                    .clickable { onPlay() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = Color.White
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(lesson.title, fontSize = (16 * scale).sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                Text("Davomiyligi: ${lesson.durationMin} daqiqa", fontSize = (13 * scale).sp, color = MutedText)
            }
            IconButton(onClick = { /* download — kelajakda */ }) {
                Icon(Icons.Filled.FileDownload, contentDescription = "Yuklab olish", tint = DarkText)
            }
        }
    }
}
