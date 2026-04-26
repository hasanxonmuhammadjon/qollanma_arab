package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.RatingItem
import com.example.qollanma.ui.components.TopBarWithBack
import com.example.qollanma.ui.theme.BlueAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.CreamBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText
import com.example.qollanma.ui.theme.OrangeAccent

@Composable
fun RatingScreen(onBack: () -> Unit) {
    val sample = listOf(
        RatingItem(1, "Aliyev Aziz", 980),
        RatingItem(2, "Karimova Madina", 945),
        RatingItem(3, "Tursunov Diyor", 910),
        RatingItem(4, "Yusupova Ayzirek", 880),
        RatingItem(5, "Nurmatov Sardor", 850)
    )
    Scaffold(
        topBar = { TopBarWithBack(title = "Reyting", onBack = onBack) },
        containerColor = CreamBg
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(sample) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = CardBg)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(36.dp).clip(CircleShape).background(if (item.rank <= 3) OrangeAccent else BlueAccent),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(item.rank.toString(), color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(item.name, modifier = Modifier.weight(1f), fontSize = 15.sp, color = DarkText)
                        Text("${item.score}", color = MutedText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
