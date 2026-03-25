package com.example.quiz.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiz.ui.theme.PixelFont

@Composable
fun Label(questao: Int) {

    Button (
        onClick = { /*TODO*/ },
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),

    ) {

        Text(
            text = "Pergunta $questao de 3",
            fontSize = 28.sp,
            fontFamily = PixelFont

        )

    }

}