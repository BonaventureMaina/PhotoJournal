package com.bonaventure.photojournal

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bonaventure.photojournal.ui.screens.*
import com.bonaventure.photojournal.ui.theme.PhotoJournalTheme
import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { }

            LaunchedEffect(Unit) {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }
            PhotoJournalTheme {
                val navController = rememberNavController()
                var capturedImageUri by remember { mutableStateOf<Uri?>(null) }

                NavHost(navController = navController, startDestination = "home") {

                    composable("home") {
                        HomeScreen(
                            onAddEntry = { navController.navigate("add_entry") },
                            onEntryClick = { id -> navController.navigate("detail/$id") }
                        )
                    }

                    composable("add_entry") {
                        AddEntryScreen(
                            capturedImageUri = capturedImageUri,
                            onNavigateToCamera = { navController.navigate("camera") },
                            onBack = {
                                capturedImageUri = null
                                navController.popBackStack()
                            }
                        )
                    }

                    composable("camera") {
                        CameraScreen(
                            onImageCaptured = { uri ->
                                capturedImageUri = uri
                                navController.popBackStack()
                            },
                            onCancel = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = "detail/{entryId}",
                        arguments = listOf(navArgument("entryId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val entryId = backStackEntry.arguments?.getInt("entryId") ?: return@composable
                        DetailScreen(
                            entryId = entryId,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
