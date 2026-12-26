package com.example.pit_boy_2026.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.geometry.Offset
import com.example.pit_boy_2026.ui.componentes.PipBoyTabBar
import com.example.pit_boy_2026.ui.temas.Pit_Boy_2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkTheme by rememberSaveable { mutableStateOf(true) }

            Pit_Boy_2026Theme(darkTheme = darkTheme) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    PantallaPrincipal(
                        modifier = Modifier.padding(innerPadding),
                        darkTheme = darkTheme,
                        onToggleTheme = { darkTheme = !darkTheme }
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}


@Composable
fun PantallaPrueba() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Fondo de la app",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineSmall
            )

            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RectangleShape
            ) {
                Text(
                    text = "Superficie: tarjeta o panel",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Button(
                onClick = {},
                shape = RectangleShape
            ) {
                Text("Color de acento")

            }
        }
    }
}

@Composable
fun PantallaPrincipal(
    modifier: Modifier = Modifier,
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    var seleccionada by rememberSaveable { mutableIntStateOf(0) }
    val pestanas = listOf("Stat", "Inv", "Data", "Map", "Radio")

    Column(modifier = modifier) {


        PipBoyTabBar(
            pestanas = pestanas,
            seleccionada = seleccionada,
            alSeleccionar = { seleccionada = it }
        )

        Text(
            text = "Pestaña seleccionada: ${pestanas[seleccionada]}",
            modifier = Modifier.padding(12.dp),
            color = MaterialTheme.colorScheme.onBackground
        )
        Button(
                onClick = onToggleTheme,
        shape = RectangleShape
        ) {
        Text(if (darkTheme) "Tema claro" else "Tema oscuro")
    }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Pit_Boy_2026Theme {
        Greeting("Android")
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaTemaOscuro() {
    Pit_Boy_2026Theme(darkTheme = true) {
        PantallaPrueba()
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaPipBoyTabBar() {
    Pit_Boy_2026Theme(darkTheme = true) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.background
        ) {
            PipBoyTabBar(
                pestanas = listOf("Stat", "Inv", "Data", "Map", "Radio"),
                seleccionada = 0,
                alSeleccionar = {}
            )
        }
    }
}
@Preview
@Composable
fun VistaPreviaPantallaPrincipal() {
    Pit_Boy_2026Theme(darkTheme = true) {
        PantallaPrincipal(
            darkTheme = true,
            onToggleTheme = {}
        )
    }
}