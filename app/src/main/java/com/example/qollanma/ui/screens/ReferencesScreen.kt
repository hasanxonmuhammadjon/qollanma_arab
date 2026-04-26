package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.DataRepository
import com.example.qollanma.data.Reference
import com.example.qollanma.ui.components.TopBarWithBack
import com.example.qollanma.ui.theme.BlueAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.CreamBg
import com.example.qollanma.ui.theme.DarkText

@Composable
fun ReferencesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val items: List<Reference> = remember {
        runCatching { DataRepository(context).loadReferences().items }.getOrDefault(emptyList())
    }
    Scaffold(
        topBar = { TopBarWithBack(title = "Foydalanilgan adabiyotlar", onBack = onBack) },
        containerColor = CreamBg
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items) { ref ->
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
                            modifier = Modifier.size(28.dp).clip(CircleShape).background(BlueAccent),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(ref.id.toString(), color = androidx.compose.ui.graphics.Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(ref.text, fontSize = 14.sp, color = DarkText, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
