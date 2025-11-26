package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

private val fondoBlanco = Color(0xFFFFFFFF)
private val textoOscuro = Color(0xFF2C3E50)
private val textoGris = Color(0xFF7F8C8D)

@Composable
fun CategoryChipRow(
    categories: List<CategoryEntity>,
    selectedId: Int?,
    onSelect: (Int?) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Chip "Todas" - Estilo moderno
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(
                    if (selectedId == null) {
                        Color(0xFFD4A5F5) // pastelMorado cuando está seleccionado
                    } else {
                        fondoBlanco
                    }
                )
                .clickable { onSelect(null) }
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Text(
                text = "Todas",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selectedId == null) FontWeight.Bold else FontWeight.Normal,
                color = if (selectedId == null) Color.White else textoGris
            )
        }

        // Chips de categorías con colores - Estilo moderno
        categories.forEach { cat ->
            val categoryColor = try {
                Color(android.graphics.Color.parseColor(cat.colorHex))
            } catch (e: Exception) {
                Color(0xFFD4A5F5) // pastelMorado por defecto
            }
            
            val isSelected = selectedId == cat.id
            
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isSelected) {
                            categoryColor
                        } else {
                            fondoBlanco
                        }
                    )
                    .clickable { onSelect(cat.id) }
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(
                                if (isSelected) Color.White else categoryColor,
                                CircleShape
                            )
                    )
                    Text(
                        text = cat.name,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) Color.White else textoOscuro
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryChipRowPreview() {
    MaterialTheme {
        CategoryChipRow(
            categories = listOf(
                CategoryEntity(id = 1, name = "Comida", colorHex = "#FF9800"),
                CategoryEntity(id = 2, name = "Transporte", colorHex = "#2196F3"),
                CategoryEntity(id = 3, name = "Ocio", colorHex = "#9C27B0")
            ),
            selectedId = 1,
            onSelect = {}
        )
    }
}

