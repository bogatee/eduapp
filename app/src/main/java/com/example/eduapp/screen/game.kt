// EduApp - Educational Maths Quiz for primary school students
// Created for CP5307 Assignment 3
package com.example.eduapp.screen

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.eduapp.helper.getBitmapFromAssetsByIndex
import com.example.eduapp.viewmodel.AppViewModel
import kotlinx.coroutines.delay
import android.media.MediaPlayer
import com.example.eduapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    currentContext: Context,
    navController: NavHostController,
    viewModel: AppViewModel,
    level: String,
    username: String,
    modifier: Modifier = Modifier
) {

    var imageIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var feedback by remember { mutableStateOf("") }
    var gameActive by remember { mutableStateOf(true) }

    val startTime = remember { System.currentTimeMillis() }
    var elapsedTime by remember { mutableStateOf(0) }
    var timerRunning by remember { mutableStateOf(true) }

    val totalQuestions = 6
    val scorePerCorrect = 10

    data class Question(
        val options: List<String>,
        val correctAnswer: String
    )

    // ========== LEVEL 1 QUESTIONS (Easy - Basic Math) ==========
    val level1Questions = listOf(
        Question(listOf("0", "5", "10", "1"), "0"),
        Question(listOf("19", "17", "21", "15"), "21"),
        Question(listOf("20", "18", "22", "24"), "20"),
        Question(listOf("70", "60", "80", "55"), "55"),
        Question(listOf("8", "6", "10", "12"), "12"),
        Question(listOf("0", "10", "20", "50"), "0")
    )

    // ========== LEVEL 2 QUESTIONS (Medium - More Challenging) ==========
    val level2Questions = listOf(
        Question(listOf("21", "30", "35", "40"), "21"),
        Question(listOf("12", "14", "23", "18"), "23"),
        Question(listOf("4", "10", "5", "7"), "4"),
        Question(listOf("3", "2", "9", "12"), "2"),
        Question(listOf("35", "44", "30", "23"), "35"),
        Question(listOf("30", "49", "50", "63"), "63")
    )

    // ========== LEVEL 3 QUESTIONS (Hard - Complex Problems) ==========
    val level3Questions = listOf(
        Question(listOf("5", "10", "4", "8"), "4"),
        Question(listOf("15", "17", "19", "21"), "17"),
        Question(listOf("2", "4", "5", "9"), "5"),
        Question(listOf("10", "20", "24", "30"), "24"),
        Question(listOf("20", "25", "30", "35"), "25"),
        Question(listOf("5", "15", "10", "4"), "4")
    )

    // Select questions based on level
    val questions = when (level) {
        "1" -> level1Questions
        "2" -> level2Questions
        "3" -> level3Questions
        else -> level1Questions
    }

    val currentQuestion = questions[imageIndex]

    val imageBitmap = remember(imageIndex, level) {
        getBitmapFromAssetsByIndex(currentContext, level, imageIndex)
    }

    // Timer
    LaunchedEffect(timerRunning) {
        while (timerRunning) {
            delay(1000)
            elapsedTime = ((System.currentTimeMillis() - startTime) / 1000).toInt()
        }
    }

    fun finishGame() {
        timerRunning = false
        gameActive = false

        val totalTime = ((System.currentTimeMillis() - startTime) / 1000).toInt()

        viewModel.addGameResult(
            username = username,
            level = level,
            score = score,
            duration = totalTime
        )

        navController.navigate("score")
    }

    fun playSound(context: Context, soundRes: Int) {
        if (!viewModel.isSoundEnabled) return

        try {
            val mp = MediaPlayer.create(context, soundRes)
            mp?.let {
                it.start()
                it.setOnCompletionListener { player ->
                    player.release()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Get color based on level
    val levelColor = when (level) {
        "1" -> Color(0xFF4CAF50)
        "2" -> Color(0xFFFF9800)
        "3" -> Color(0xFFF44336)
        else -> Color(0xFF2196F3)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "📚 Level $level - $username",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = levelColor
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            // ========== STATS CARD (Time, Player, Level, Question, Score) ==========
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1A1A2E)
                ),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    // First Row: Timer and Score
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "⏱️", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${elapsedTime / 60}:${String.format("%02d", elapsedTime % 60)}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4CAF50)
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "⭐", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "$score",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFC107)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Second Row: Player and Level
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "👤", fontSize = 16.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = username,
                                fontSize = 14.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(levelColor)
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "Level $level",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Third Row: Question Progress
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "📖 Question ${String.format("%02d", imageIndex + 1)} / $totalQuestions",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFFB0BEC5)
                        )
                    }

                    // Progress Bar
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color(0xFF333344))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(((imageIndex + 1).toFloat() / totalQuestions))
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(levelColor, levelColor.copy(alpha = 0.6f))
                                    )
                                )
                        )
                    }
                }
            }

            // ========== QUESTION IMAGE CARD (PERFECT SIZE) ==========
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)  // ← PERFECT SIZE - Not too big, not too small
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (imageBitmap != null) {
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = "Image at index $imageIndex",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Text(
                            text = "🖼️ Image not found",
                            color = Color.Gray
                        )
                    }
                }
            }

            // Question Number Badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(levelColor.copy(alpha = 0.15f))
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Question ${imageIndex + 1} of $totalQuestions",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = levelColor
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ========== ANSWER BUTTONS (2x2 GRID) ==========
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // First Row of buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentQuestion.options.take(2).forEach { option ->
                        Button(
                            onClick = {
                                if (!gameActive) return@Button

                                val isCorrect = option == currentQuestion.correctAnswer

                                if (isCorrect) {
                                    score += scorePerCorrect
                                    feedback = "✅ Correct!"
                                    playSound(currentContext, R.raw.correct)
                                } else {
                                    feedback = "❌ Wrong! Answer: ${currentQuestion.correctAnswer}"
                                    playSound(currentContext, R.raw.wrong)
                                }

                                if (imageIndex < totalQuestions - 1) {
                                    imageIndex++
                                    feedback = ""
                                } else {
                                    finishGame()
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(55.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2D2D44)
                            )
                        ) {
                            Text(
                                text = option,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Second Row of buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentQuestion.options.drop(2).forEach { option ->
                        Button(
                            onClick = {
                                if (!gameActive) return@Button

                                val isCorrect = option == currentQuestion.correctAnswer

                                if (isCorrect) {
                                    score += scorePerCorrect
                                    feedback = "✅ Correct!"
                                    playSound(currentContext, R.raw.correct)
                                } else {
                                    feedback = "❌ Wrong! Answer: ${currentQuestion.correctAnswer}"
                                    playSound(currentContext, R.raw.wrong)
                                }

                                if (imageIndex < totalQuestions - 1) {
                                    imageIndex++
                                    feedback = ""
                                } else {
                                    finishGame()
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(55.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2D2D44)
                            )
                        ) {
                            Text(
                                text = option,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ========== FEEDBACK CARD ==========
            if (feedback.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (feedback.contains("Correct")) Color(0xFF1B5E20) else Color(0xFFB71C1C)
                    )
                ) {
                    Text(
                        text = feedback,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}