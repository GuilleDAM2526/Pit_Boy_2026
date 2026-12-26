package com.example.pit_boy_2026.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PipBoyTabBar(
    pestanas: List<String>,
        seleccionada: Int,
        alSeleccionar: (Int) -> Unit,
        modifier: Modifier = Modifier,
        tamanoTexto: TextUnit = 18.sp
    ) {
        val fondo = MaterialTheme.colorScheme.background
        val verde = MaterialTheme.colorScheme.primary

        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(40.dp)
        ) {
            // Línea horizontal detrás de los nombres
            Canvas(modifier = Modifier.fillMaxSize()) {
                if (pestanas.isNotEmpty() && seleccionada in pestanas.indices) {
                    val baseY = size.height * 0.88f
                    val raisedY = size.height * 0.50f
                    val tabWidth = size.width / pestanas.size
                    val left = seleccionada * tabWidth
                    val right = left + tabWidth
                    val lineWidth = 1.dp.toPx()

                    // Linea baja a ambos lados de la seleccionada
                    drawLine(verde, Offset(0f, baseY), Offset(left, baseY), lineWidth)
                    drawLine(verde, Offset(right, baseY), Offset(size.width, baseY), lineWidth)

                    // Contorno elevado de la seleccionada, abierto por abajo
                    drawLine(verde, Offset(left, baseY), Offset(left, raisedY), lineWidth)
                    drawLine(verde, Offset(left, raisedY), Offset(right, raisedY), lineWidth)
                    drawLine(verde, Offset(right, raisedY), Offset(right, baseY), lineWidth)
                }

            }

            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                pestanas.forEachIndexed { indice, nombre ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { alSeleccionar(indice) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = nombre.uppercase(),
                            modifier = Modifier
                                .background(fondo)
                                .padding(horizontal = 11.dp),
                            color = if (indice == seleccionada) {
                                verde
                            } else {
                                verde.copy(alpha = 0.75f)
                            },
                            fontSize = tamanoTexto,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }
        }
    }
