package com.example.jasonpractice

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.jasonpractice.Model.BottomAppBar
import com.example.jasonpractice.Model.Screen
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json


@Composable
fun BottomAppBarWithNavigation(jsonData: String,navController: NavHostController) {

    val json = Json { ignoreUnknownKeys = true }
    val screens = json.decodeFromString<List<Screen>>(jsonData)

    BottomAppBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = androidx.compose.ui.graphics.Color.White,
        contentColor = androidx.compose.ui.graphics.Color.Black,
        tonalElevation = 8.dp
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (item in screens[0].bottomAppBar!!) {
                NavigationItem(navController, item)
            }
        }
    }
}

@Composable
fun NavigationItem(
    navController: NavHostController,
    bottomAppBar: BottomAppBar
) {
    IconButton(
        onClick = {
            when (bottomAppBar.action.type) {
                "navigate" -> navController.navigate(bottomAppBar.action.screenId)
            }
        }
    ) {
        AsyncImage(
            model = bottomAppBar.icon,
            contentDescription = bottomAppBar.label,
            modifier = Modifier.size(32.dp)
        )
    }
}



