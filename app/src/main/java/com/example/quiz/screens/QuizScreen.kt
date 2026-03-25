package com.example.quiz.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.example.quiz.R
import com.example.quiz.components.Label
import com.example.quiz.components.LogoApp
import com.example.quiz.components.QuestionCard
import com.example.quiz.viewModel.QuestionCardViewModel

@Composable
fun QuizScreen(
    modifier: Modifier,
    questionCardViewModel: QuestionCardViewModel
) {

    val numeroQuestao by questionCardViewModel.questao.observeAsState(1)

    Column(
        modifier = Modifier
            .background(colorResource(R.color.corQuiz))
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        LogoApp(75.dp)
        Spacer(Modifier.height(20.dp))
        Label(numeroQuestao)
        Spacer(Modifier.height(20.dp))
        QuestionCard(numeroQuestao)

    }
}