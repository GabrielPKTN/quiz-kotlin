package com.example.quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.slideOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quiz.screens.QuizScreen
import com.example.quiz.screens.StartScreen
import com.example.quiz.ui.theme.QuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

//                    val navController = rememberNavController()
//
//                    NavHost(
//                        navController = navController,
//                        startDestination = "startPage"
//                    ) {
//
//                        composable(route = "startPage") { StartScreen(modifier = Modifier.padding(innerPadding)) }
//                        composable (route = "quizPage") { QuizScreen(modifier = Modifier.padding(innerPadding)) }
//
//                    }

                    QuizScreen(modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}

