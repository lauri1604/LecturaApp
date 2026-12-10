package com.example.lecturaapp.ui
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lecturaapp.ui.screens.InicioScreen
import com.example.lecturaapp.ui.screens.Resumenscreen

private object LecturaApp{
    const val Inicio = "inicio"
    const val Resumen = "resumen"
}

@Composable
fun LecturaApp() {
    val lecturaController = rememberNavController()
    val lecturaViewModel: LecturaViewModel = viewModel()
    val uiState by lecturaViewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = lecturaController,
            startDestination = LecturaApp.Inicio,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(LecturaApp.Inicio) {
                InicioScreen(
                    librosLeidos = uiState.librosLeidos,
                    onSumar = { lecturaViewModel.sumarLibro() },
                    onRestar = { lecturaViewModel.restarLibro() },
                    onResumen = { lecturaController.navigate(LecturaApp.Resumen) }
                )
            }

            composable(LecturaApp.Resumen) {
                Resumenscreen(
                    librosLeidos = uiState.librosLeidos,
                    onVolver = { lecturaController.popBackStack() }
                )
            }
        }
    }
}
