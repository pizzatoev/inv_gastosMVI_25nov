package com.example.inv_gastosmvi_25nov.feature_expense_form.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

@Composable
fun DropdownMenuCategories(
    categories: List<CategoryEntity>,
    selectedId: Int?,
    onSelect: (Int?) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val selectedCategory = categories.firstOrNull { it.id == selectedId }
    
    val selectedColor = selectedCategory?.let { cat ->
        try {
            Color(android.graphics.Color.parseColor(cat.colorHex))
        } catch (e: Exception) {
            MaterialTheme.colorScheme.primary
        }
    } ?: MaterialTheme.colorScheme.primary

    Column {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (selectedCategory != null) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .background(selectedColor, CircleShape)
                        )
                    }
                    Text(
                        selectedCategory?.name ?: "Selecciona categoría",
                        color = if (selectedCategory == null) {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
                Icon(
                    imageVector = if (expanded) {
                        Icons.Filled.KeyboardArrowUp
                    } else {
                        Icons.Filled.KeyboardArrowDown
                    },
                    contentDescription = null
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            if (categories.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("No hay categorías disponibles") },
                    onClick = { expanded = false },
                    enabled = false
                )
            } else {
                categories.forEach { category ->
                    val categoryColor = try {
                        Color(android.graphics.Color.parseColor(category.colorHex))
                    } catch (e: Exception) {
                        MaterialTheme.colorScheme.primary
                    }
                    
                    DropdownMenuItem(
                        text = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .background(categoryColor, CircleShape)
                                )
                                Text(category.name)
                            }
                        },
                        onClick = {
                            onSelect(category.id)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DropdownMenuCategoriesPreview() {
    MaterialTheme {
        DropdownMenuCategories(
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
