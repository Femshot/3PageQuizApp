package com.example.a3pagequizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a3pagequizapp.ui.theme.HomeScreen
import com.example.a3pagequizapp.ui.theme._3PageQuizAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _3PageQuizAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    AppNavigation(
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    HomeScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController: NavHostController = rememberNavController()

    NavHost(navController, "start") {
        composable(route = "start") {
            StartScreen(
                modifier
            ) { navController.navigate(it) }
        }

        composable(
            route = "quiz",
        ) {
            QuizScreen() { navController.navigate(it) }
        }

        composable(
            route = "result/{answer}",
            arguments = listOf(
                navArgument("answer") {
                    type = NavType.StringType
                }
            )
        ) {
            val answer = it.arguments?.getString("answer")
            ResultScreen(modifier, answer.toString()) {
                navController.navigate("quiz") {
                    popUpTo("quiz") { /*inclusive = true*/ }
//                    launchSingleTop = true
                }
            }
        }
    }
}
