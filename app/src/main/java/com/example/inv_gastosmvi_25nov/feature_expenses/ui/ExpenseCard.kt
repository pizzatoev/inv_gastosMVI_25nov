package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

private val fondoBlanco = Color(0xFFFFFFFF)
private val textoOscuro = Color(0xFF2C3E50)
private val textoGris = Color(0xFF7F8C8D)

@Composable
fun ExpenseCard(
    description: String, 
    amount: Double, 
    date: Long,
    categoryName: String? = null,
    categoryColor: String? = null
) {

    val formattedDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(date))
    val formattedAmount = String.format(Locale.getDefault(), "%.2f", amount)
    
    val categoryColor = try {
        Color(android.graphics.Color.parseColor(categoryColor ?: "#D4A5F5"))
    } catch (e: Exception) {
        Color(0xFFD4A5F5) // pastelMorado por defecto
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = Color.Black.copy(alpha = 0.06f)
            )
            .clip(RoundedCornerShape(20.dp))
            .background(fondoBlanco)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Contenido principal
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Descripción
                Text(
                    text = description.ifEmpty { "Sin descripción" },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = textoOscuro
                )
                
                // Fecha y categoría
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CalendarToday,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = textoGris
                        )
                        Text(
                            text = formattedDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = textoGris
                        )
                    }
                    
                    categoryName?.let {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(categoryColor.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(categoryColor, CircleShape)
                                )
                                Text(
                                    text = it,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = categoryColor
                                )
                            }
                        }
                    }
                }
            }
            
            // Monto destacado
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Bs",
                    style = MaterialTheme.typography.labelSmall,
                    color = textoGris
                )
                Text(
                    text = formattedAmount,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = categoryColor
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseCardPreview() {
    MaterialTheme {
        ExpenseCard(
            description = "Almuerzo en restaurante",
            amount = 45.50,
            date = System.currentTimeMillis(),
            categoryName = "Comida",
            categoryColor = "#FF9800"
        )
    }
}

