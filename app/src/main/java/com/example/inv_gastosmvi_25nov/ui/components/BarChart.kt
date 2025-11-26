package com.example.inv_gastosmvi_25nov.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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

data class BarChartData(
    val label: String,
    val expenses: Double,
    val incomes: Double
)

@Composable
fun BarChart(
    data: List<BarChartData>,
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

    val maxValue = data.maxOfOrNull { maxOf(it.expenses, it.incomes) } ?: 1.0
    val barColors = listOf(
        Color(0xFFFFB3BA), // Naranja coral para gastos
        Color(0xFFA8E6CF)  // Verde menta para ingresos
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Leyenda
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(barColors[0], RoundedCornerShape(4.dp))
                )
                Text(
                    text = "Gastos",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(barColors[1], RoundedCornerShape(4.dp))
                )
                Text(
                    text = "Ingresos",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Gráfico de barras
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 8.dp, vertical = 16.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawBarChart(data, maxValue, barColors)
            }
        }

        // Etiquetas
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            data.forEach { item ->
                Text(
                    text = item.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

private fun DrawScope.drawBarChart(
    data: List<BarChartData>,
    maxValue: Double,
    colors: List<Color>
) {
    if (maxValue == 0.0) return

    val barWidth = (size.width / data.size) * 0.25f
    val spacing = (size.width / data.size) * 0.15f
    val paddingBottom = 30.dp.toPx()
    val paddingTop = 20.dp.toPx()
    val chartHeight = size.height - paddingBottom - paddingTop
    val baseY = size.height - paddingBottom

    data.forEachIndexed { index, item ->
        val groupX = spacing + (index * (size.width / data.size))
        val centerX = groupX + (size.width / data.size) / 2f

        // Calcular alturas de las barras
        val expensesHeight = if (item.expenses > 0) {
            (item.expenses.toFloat() / maxValue.toFloat()) * chartHeight
        } else 0f

        val incomesHeight = if (item.incomes > 0) {
            (item.incomes.toFloat() / maxValue.toFloat()) * chartHeight
        } else 0f

        val barSpacing = 4.dp.toPx()

        // Dibujar barra de gastos (izquierda)
        if (expensesHeight > 0) {
            drawRoundRect(
                color = colors[0],
                topLeft = Offset(centerX - barWidth - barSpacing, baseY - expensesHeight),
                size = Size(barWidth, expensesHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
        }

        // Dibujar barra de ingresos (derecha)
        if (incomesHeight > 0) {
            drawRoundRect(
                color = colors[1],
                topLeft = Offset(centerX + barSpacing, baseY - incomesHeight),
                size = Size(barWidth, incomesHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
        }
    }
}

