package com.example.trivialapp_base.view

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.trivialapp_base.viewmodel.GameViewModel

@Composable
fun GameScreen(navController: NavController, viewModel: GameViewModel) {
    Box(modifier = Modifier
        .fillMaxSize()) {
        Text(text = "Question Statement", modifier = Modifier.align(Alignment.Center))
        Text(text = "Round /10")
    }
    Box(modifier = Modifier
        .fillMaxSize()){
        Button(onClick = {}) {
            Text(text = "Answer 1")
        }
        Button(onClick = {}) {
            Text(text = "Answer 2")
        }
        Button(onClick = {}) {
            Text(text = "Answer 1")
        }
        Button(onClick = {}) {
            Text(text = "Answer 1")
        }
    }
}