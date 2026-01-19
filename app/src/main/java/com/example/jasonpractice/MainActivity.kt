package com.example.jasonpractice

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jasonpractice.ui.theme.JasonPracticeTheme
import java.io.IOException

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JasonPracticeTheme {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    val navController = rememberNavController()
                    val context: Context = LocalContext.current
                    val jsonData = readDataFromAssets(context)
                    NavGraph(navController = navController)
                    BottomAppBarWithNavigation(jsonData,navController)
                }
            }
        }
    }
}

fun readDataFromAssets(context: Context): String {
    val assetManager = context.assets
    return try {
        val inputStream = assetManager.open("scratch.json")
        val size = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        String(buffer, Charsets.UTF_8)
    } catch (e: IOException) {
        e.printStackTrace()
        ""
    }
}


@Composable
fun SecondPreview() {
    val context: Context = LocalContext.current
    val jsonData = readDataFromAssets(context)
    EventScreen(jsonData)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JasonPracticeTheme {
        SecondPreview()
    }
}

@Composable
fun NavGraph(navController:NavHostController) {
    val context: Context = LocalContext.current
    val jsonData = readDataFromAssets(context)
    NavHost(navController, startDestination = "HomeScreen") {
        composable("HomeScreen") {
            HomeScreen(jsonData, navController)
        }
        composable("EventScreen") {
            EventScreen(jsonData)
        }
        composable("MonitoringScreen") {
            MonitoringScreen(jsonData)
        }
        composable("AccountScreen") {
            AccountScreen(jsonData)
        }
        composable("DetailsScreen") {
            DetailsScreen(jsonData)
        }
    }
}

