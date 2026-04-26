package com.example.qollanma.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.qollanma.ui.components.AppHeader
import com.example.qollanma.ui.components.HeaderMenuItem
import com.example.qollanma.ui.screens.AboutScreen
import com.example.qollanma.ui.screens.AudioTabScreen
import com.example.qollanma.ui.screens.ExercisesScreen
import com.example.qollanma.ui.screens.LessonsScreen
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.HeaderBg
import com.example.qollanma.ui.theme.OrangeAccent

private data class TabSpec(val key: String, val label: String, val icon: ImageVector)

@Composable
fun MainShell(
    appState: AppState,
    onTopicClick: (String) -> Unit,
    onExerciseCategoryClick: (String) -> Unit,
    onMenuItem: (HeaderMenuItem) -> Unit
) {
    val tabs = listOf(
        TabSpec("about",     "Qo'llanma", Icons.AutoMirrored.Filled.MenuBook),
        TabSpec("lessons",   "Mavzular",  Icons.AutoMirrored.Filled.ListAlt),
        TabSpec("exercises", "Topshiriq", Icons.Filled.AssignmentTurnedIn),
        TabSpec("audio",     "Audio",     Icons.Filled.Headphones)
    )
    var selected by rememberSaveable { mutableIntStateOf(1) }

    Scaffold(
        topBar = {
            AppHeader(
                role = appState.role,
                scalePercent = appState.scalePercent,
                onScaleDown = appState::scaleDown,
                onScaleReset = appState::scaleReset,
                onScaleUp = appState::scaleUp,
                onMenuItem = onMenuItem,
                onRoleClick = appState::toggleRole
            )
        },
        bottomBar = {
            NavigationBar(containerColor = CardBg) {
                tabs.forEachIndexed { index, t ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(t.icon, contentDescription = t.label) },
                        label = { Text(t.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = OrangeAccent,
                            selectedTextColor = OrangeAccent,
                            indicatorColor = HeaderBg
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (tabs[selected].key) {
                "about"     -> AboutScreen(appState)
                "lessons"   -> LessonsScreen(appState, onTopicClick)
                "exercises" -> ExercisesScreen(appState, onExerciseCategoryClick)
                "audio"     -> AudioTabScreen(appState)
            }
        }
    }
}
