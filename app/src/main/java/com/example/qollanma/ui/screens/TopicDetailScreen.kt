package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.DataRepository
import com.example.qollanma.data.Topic
import com.example.qollanma.data.VocabItem
import com.example.qollanma.ui.components.TopBarWithBack
import com.example.qollanma.ui.theme.ArabicAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.CreamBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText

@Composable
fun TopicDetailScreen(topicFile: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val topic: Topic? = remember(topicFile) {
        runCatching { DataRepository(context).loadTopic(topicFile) }.getOrNull()
    }

    Scaffold(
        topBar = { TopBarWithBack(title = topic?.title ?: "Mavzu", onBack = onBack) },
        containerColor = CreamBg
    ) { padding ->
        if (topic == null) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Mavzu yuklanmadi.")
            }
            return@Scaffold
        }
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (topic.theory.isNotEmpty()) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = CardBg)) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                topic.arabic,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ArabicAccent,
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(topic.theory, fontSize = 14.sp, color = DarkText)
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Lug'at",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MutedText,
                        modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                    )
                }
            }
            items(topic.vocab) { item ->
                VocabRow(item)
            }
        }
    }
}

@Composable
private fun VocabRow(item: VocabItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                item.uz,
                fontSize = 16.sp,
                color = DarkText,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant)
            )
            Text(
                item.ar,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkText,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            )
        }
    }
}

