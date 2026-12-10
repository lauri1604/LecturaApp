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
fun InicioScreen(modifier: Modifier = Modifier, librosLeidos: Int, onSumar: () -> Unit, onRestar: ()
-> Unit, onResumen: () -> Unit) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.control_de_lectura),
            fontSize = 30.sp, style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.libros_leidos)} $librosLeidos",
            fontSize = 27.sp)
        Spacer(modifier = modifier.height(12.dp))
        Button(onClick = onSumar) {
            Text(stringResource(R.string.añadir_libro),
                fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onClick = onRestar) {
            Text(stringResource(R.string.restar_libro),
                fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onClick = onResumen) {
            Text(stringResource(R.string.ver_resumen),
                fontSize = 24.sp)
        }
    }
}

@Preview(name = "InicioScreen", showBackground = true)
@Composable
private fun InicioScreenPreview() {
    LecturaAppTheme {
        InicioScreen(librosLeidos = 0, onSumar = {}, onRestar = {}){}
    }
}