package com.example.quiz.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiz.R

@Composable
fun QuizScreen(modifier: Modifier) {

    Column(
        modifier = Modifier
            .background(colorResource(R.color.corHome))
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Image(
            painter = painterResource(R.drawable.quiz),
            contentDescription = "logo quiz",
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

    }

}

@Composable
fun StartButton() {

    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {

        Text(
            text = "QUIZATRON 3000",
            fontSize = 20.sp
        )

        Button(
            onClick = (TODO())
        ) {
            Text(
                text = "COMEÇAR!"
            )
        }

    }

}