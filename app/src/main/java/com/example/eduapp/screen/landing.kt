// EduApp - Educational Maths Quiz for primary school students
// Created for CP5307 Assignment 3
package com.example.eduapp.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.eduapp.R
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingScreen(navController: NavHostController, modifier: Modifier = Modifier) {

    var username by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf("1") }

    val context = LocalContext.current

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF1E3C72), Color(0xFF2A5298))
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Educational App") }) }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(gradient)
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome to Educational App",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.brain_test),
                    contentDescription = "App Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Enter Username") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.LightGray,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Select Level", color = Color.White)

            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LevelButton("1", selectedLevel) { selectedLevel = "1" }
                LevelButton("2", selectedLevel) { selectedLevel = "2" }
                LevelButton("3", selectedLevel) { selectedLevel = "3" }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    if (username.isBlank()) {
                        Toast.makeText(
                            context,
                            "⚠ Please enter username",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        val safeUsername = URLEncoder.encode(
                            username,
                            StandardCharsets.UTF_8.toString()
                        )
                        navController.navigate("game/$selectedLevel/$safeUsername")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(" Start Game")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { navController.navigate("setting") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(" Settings")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { navController.navigate("score") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(" View Scores")
            }
        }
    }
}

@Composable
fun LevelButton(
    level: String,
    selectedLevel: String,
    onClick: () -> Unit
) {
    val isSelected = level == selectedLevel

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF00C853) else Color.Gray
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text("Level $level", color = Color.White)
    }
}