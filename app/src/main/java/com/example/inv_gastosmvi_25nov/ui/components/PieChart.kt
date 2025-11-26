package com.example.inv_gastosmvi_25nov.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.inv_gastosmvi_25nov.ui.screens.CategoryExpenseData
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun PieChart(
    data: List<CategoryExpenseData>,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No hay datos para mostrar",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Gráfico circular (más pequeño, a la izquierda)
        Box(
            modifier = Modifier
                .size(140.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawPieChart(data)
            }
        }

        // Leyenda (a la derecha)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            data.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .background(
                                    Color(android.graphics.Color.parseColor(item.category.colorHex)),
                                    androidx.compose.foundation.shape.CircleShape
                                )
                        )
                        Text(
                            text = item.category.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = "${String.format("%.1f", item.percentage)}%",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawPieChart(data: List<CategoryExpenseData>) {
    val total = data.sumOf { it.percentage.toDouble() }.toFloat()
    if (total == 0f) return

    val minSize = size.minDimension
    val radius = minSize / 2f
    val center = Offset(size.width / 2f, size.height / 2f)

    var startAngle = -90f // Comenzar desde arriba

    data.forEach { item ->
        val sweepAngle = (item.percentage / total) * 360f
        val color = Color(android.graphics.Color.parseColor(item.category.colorHex))

        // Dibujar segmento
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2f, radius * 2f)
        )

        // Dibujar borde blanco entre segmentos
        if (sweepAngle > 0.1f) {
            val endAngle = startAngle + sweepAngle
            val startRad = Math.toRadians(startAngle.toDouble())
            val endRad = Math.toRadians(endAngle.toDouble())

            // Borde inicial
            drawLine(
                color = Color.White,
                start = center,
                end = Offset(
                    center.x + radius * cos(startRad).toFloat(),
                    center.y + radius * sin(startRad).toFloat()
                ),
                strokeWidth = 2.dp.toPx()
            )

            // Borde final
            drawLine(
                color = Color.White,
                start = center,
                end = Offset(
                    center.x + radius * cos(endRad).toFloat(),
                    center.y + radius * sin(endRad).toFloat()
                ),
                strokeWidth = 2.dp.toPx()
            )
        }

        startAngle += sweepAngle
    }
}

