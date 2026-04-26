package com.example.qollanma.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

class AppState(initialRole: String, initialScale: Int) {
    var role by mutableStateOf(initialRole)
    var scalePercent by mutableIntStateOf(initialScale)

    fun toggleRole() { role = if (role == "student") "teacher" else "student" }
    fun scaleUp()    { if (scalePercent < 150) scalePercent += 10 }
    fun scaleDown()  { if (scalePercent > 70)  scalePercent -= 10 }
    fun scaleReset() { scalePercent = 100 }
}

@Composable
fun rememberAppState(): AppState = remember { AppState("student", 100) }
