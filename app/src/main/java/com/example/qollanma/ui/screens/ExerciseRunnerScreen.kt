package com.example.qollanma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.audio.AudioPlayer
import com.example.qollanma.data.DataRepository
import com.example.qollanma.data.Exercise
import com.example.qollanma.data.ExerciseSet
import com.example.qollanma.ui.components.TopBarWithBack
import com.example.qollanma.ui.theme.BlueAccent
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.CreamBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.ErrorRed
import com.example.qollanma.ui.theme.MutedText
import com.example.qollanma.ui.theme.OrangeAccent
import com.example.qollanma.ui.theme.SuccessGreen

@Composable
fun ExerciseRunnerScreen(categoryId: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val set: ExerciseSet? = remember(categoryId) {
        runCatching { DataRepository(context).loadExerciseSet(categoryId) }.getOrNull()
    }
    val player = remember { AudioPlayer(context) }
    DisposableEffect(Unit) { onDispose { player.stop() } }

    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var userAnswer by rememberSaveable(currentIndex) { mutableStateOf("") }
    var checked by rememberSaveable(currentIndex) { mutableStateOf(false) }
    var correct by rememberSaveable(currentIndex) { mutableStateOf(false) }
    var score by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        topBar = { TopBarWithBack(title = set?.title ?: "Mashqlar", onBack = onBack) },
        containerColor = CreamBg
    ) { padding ->
        if (set == null || set.exercises.isEmpty()) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Mashqlar topilmadi.")
            }
            return@Scaffold
        }

        val exercise = set.exercises[currentIndex.coerceIn(0, set.exercises.size - 1)]
        val total = set.exercises.size

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text("${currentIndex + 1} / $total", color = MutedText, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (currentIndex + 1) / total.toFloat() },
                modifier = Modifier.fillMaxWidth(),
                color = OrangeAccent
            )
            Spacer(Modifier.height(16.dp))

            Card(colors = CardDefaults.cardColors(containerColor = CardBg)) {
                Column(Modifier.padding(16.dp)) {
                    Text(exercise.question, fontSize = 17.sp, color = DarkText, fontWeight = FontWeight.Medium)
                    if (exercise.audio.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            FilledIconButton(
                                onClick = { player.play(exercise.audio) },
                                colors = IconButtonDefaults.filledIconButtonColors(containerColor = OrangeAccent)
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = "Tinglash", tint = Color.White)
                            }
                            Spacer(Modifier.width(8.dp))
                            Text("Audioni tinglang", color = MutedText)
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            when (exercise.type) {
                "multiple_choice" -> ChoiceList(
                    options = exercise.options,
                    selected = userAnswer,
                    enabled = !checked,
                    correctAnswer = exercise.answer,
                    showResult = checked,
                    onSelect = { userAnswer = it }
                )
                else -> AnswerField(
                    value = userAnswer,
                    enabled = !checked,
                    onChange = { userAnswer = it }
                )
            }

            if (exercise.hint.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text("💡 ${exercise.hint}", fontSize = 13.sp, color = MutedText)
            }

            Spacer(Modifier.height(16.dp))

            if (checked) {
                Text(
                    if (correct) "✓ To'g'ri javob!" else "✗ To'g'ri javob: ${exercise.answer}",
                    color = if (correct) SuccessGreen else ErrorRed,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = {
                        if (currentIndex < set.exercises.size - 1) {
                            currentIndex += 1
                        } else {
                            currentIndex = 0
                            score = 0
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent)
                ) {
                    Text(if (currentIndex < set.exercises.size - 1) "Keyingi" else "Boshidan boshlash")
                }
            } else {
                Button(
                    onClick = {
                        val isCorrect = userAnswer.trim().equals(exercise.answer.trim(), ignoreCase = true)
                        correct = isCorrect
                        if (isCorrect) score += 1
                        checked = true
                    },
                    enabled = userAnswer.isNotBlank(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = BlueAccent)
                ) {
                    Text("Tekshirish")
                }
            }

            Spacer(Modifier.height(8.dp))
            Text("Ball: $score", color = MutedText, fontSize = 13.sp)
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun ChoiceList(
    options: List<String>,
    selected: String,
    enabled: Boolean,
    correctAnswer: String,
    showResult: Boolean,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { opt ->
            val bg = when {
                showResult && opt == correctAnswer -> SuccessGreen.copy(alpha = 0.18f)
                showResult && opt == selected && opt != correctAnswer -> ErrorRed.copy(alpha = 0.18f)
                opt == selected -> OrangeAccent.copy(alpha = 0.18f)
                else -> CardBg
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg)
                    .clickable(enabled = enabled) { onSelect(opt) }
                    .padding(14.dp)
            ) {
                Text(opt, fontSize = 16.sp, color = DarkText)
            }
        }
    }
}

@Composable
private fun AnswerField(value: String, enabled: Boolean, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Javobingizni yozing") },
        singleLine = false
    )
}
