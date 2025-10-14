package com.example.a3pagequizapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartScreen(modifier: Modifier = Modifier, navigateTo: (String) -> Unit) {

    Box(modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center) {
        Button(
            onClick = {
                navigateTo("quiz")
            },
            modifier = Modifier.size(140.dp, 50.dp)
        ) {
            Text("Start Quiz")
        }
    }
}