package com.example.qollanma.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.data.AboutContent
import com.example.qollanma.data.DataRepository
import com.example.qollanma.ui.AppState
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.MutedText

@Composable
fun AboutScreen(appState: AppState) {
    val context = LocalContext.current
    val about: AboutContent? = remember {
        runCatching { DataRepository(context).loadAbout() }.getOrNull()
    }
    val scale = appState.scalePercent / 100f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (about == null) {
            Text("Ma'lumot yuklanmadi.")
            return
        }

        about.sections.forEachIndexed { idx, section ->
            Text(
                text = section.heading,
                fontSize = (22 * scale).sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = if (idx == 0) 4.dp else 24.dp, bottom = 12.dp)
            )
            Text(
                text = section.body,
                fontSize = (15 * scale).sp,
                lineHeight = (22 * scale).sp,
                color = DarkText,
                textAlign = TextAlign.Justify
            )
        }

        Spacer(Modifier.height(28.dp))
        Text(
            text = "${about.author} • ${about.org}",
            fontSize = (13 * scale).sp,
            color = MutedText,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
    }
}
