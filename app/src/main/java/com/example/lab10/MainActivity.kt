package com.example.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.lab10.data.local.AppDatabase
import com.example.lab10.data.remote.FirebaseRepository
import com.example.lab10.data.repository.ItemRepository
import com.example.lab10.ui.HomeScreen
import com.example.lab10.ui.ItemEntryScreen
import com.example.lab10.viewmodel.ItemViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.create(this)
        val repo = ItemRepository(db.itemDao(), FirebaseRepository())
        val viewModel = ItemViewModel(repo)

        setContent {
            var currentScreen by remember { mutableStateOf("home") }

            when (currentScreen) {
                "home" -> HomeScreen(
                    viewModel = viewModel,
                    onNavigateToItemEntry = { currentScreen = "entry" }
                )
                "entry" -> ItemEntryScreen(
                    navigateBack = { currentScreen = "home" },
                    onNavigateUp = { currentScreen = "home" },
                    viewModel = viewModel
                )
            }
        }
    }
}
