package com.example.lecturaapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lecturaapp.R
import com.example.lecturaapp.theme.LecturaAppTheme

@Composable
fun Resumenscreen(modifier: Modifier = Modifier, librosLeidos: Int, onVolver: () -> Unit) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.resumen),
            style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.libros_leidos)} $librosLeidos",
            fontSize = 30.sp)
        Spacer(modifier = modifier.height(16.dp))
        if (librosLeidos >= 5) {
            Text(stringResource(R.string.buen_habito_lector),
                fontSize = 24.sp)
        } else {
            Text(stringResource(R.string.mal_habito_lector),
                fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(16.dp))
        Button(onClick = onVolver) {
            Text(stringResource(R.string.volver),
            fontSize = 24.sp)
        }
    }
}

@Preview(name = "ResumenScreen", showBackground = true)
@Composable
private fun ResumenScreenPreview() {
    LecturaAppTheme {
        Resumenscreen(librosLeidos = 0, onVolver = {})
    }
}