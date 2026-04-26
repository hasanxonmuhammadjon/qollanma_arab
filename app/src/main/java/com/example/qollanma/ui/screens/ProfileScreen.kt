package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.ui.AppState
import com.example.qollanma.ui.components.TopBarWithBack
import com.example.qollanma.ui.theme.BlueAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.CreamBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText
import com.example.qollanma.ui.theme.OrangeAccent

@Composable
fun ProfileScreen(appState: AppState, onBack: () -> Unit) {
    Scaffold(
        topBar = { TopBarWithBack(title = "Profil", onBack = onBack) },
        containerColor = CreamBg
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(96.dp).clip(CircleShape).background(BlueAccent),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text("Foydalanuvchi", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = DarkText)
            Text("Roli: ${appState.role}", color = MutedText)
            Spacer(Modifier.height(24.dp))

            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CardBg)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Sozlamalar", fontWeight = FontWeight.SemiBold, color = DarkText)
                    Spacer(Modifier.height(8.dp))
                    Text("Matn o'lchami: ${appState.scalePercent}%", color = MutedText)
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = appState::toggleRole,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent)
            ) {
                Text(if (appState.role == "student") "Ustozga o'tish" else "Talabaga o'tish")
            }
        }
    }
}
