package com.example.quiz.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun QuestionCard(
    questao: Int,
    atualizarQuestao: (Int) -> Unit
) {

    Card(

        modifier = Modifier
            .height(300.dp)
            .fillMaxWidth()

    ) {



    }

}