package com.example.contadordecafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaContador()
            }
        }
    }
}

@Composable
fun PantallaContador() {
    // Estado
    var contador by remember { mutableStateOf(0) }

    ContadorUI(
        contador = contador,
        onIncrementar = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

@Composable
fun ContadorUI(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Tazas de café: $contador",
            fontSize = 24.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onIncrementar) {
            Text("Añadir taza ☕")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onReiniciar) {
            Text("Reiniciar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Condicional
        if (contador >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 18.sp
            )
        }
    }
}