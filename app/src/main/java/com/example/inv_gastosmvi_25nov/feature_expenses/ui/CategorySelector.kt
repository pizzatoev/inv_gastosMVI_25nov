package com.example.inv_gastosmvi_25nov.feature_expenses.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inv_gastosmvi_25nov.data.local.entity.CategoryEntity

@Composable
fun CategorySelector(
    categories: List<CategoryEntity>,
    selectedId: Int?,
    onSelect: (Int?) -> Unit,
    onManageCategories: () -> Unit
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

        // Botón "Todas"
        Button(
            onClick = { onSelect(null) },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedId == null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Todas")
        }

        // Botón seleccionar categoría (simple versión)
        Button(onClick = onManageCategories) {
            Text("Categorías")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategorySelectorPreview() {
    MaterialTheme {
        CategorySelector(
            categories = listOf(
                CategoryEntity(id = 1, name = "Comida", colorHex = "#FF9800"),
                CategoryEntity(id = 2, name = "Transporte", colorHex = "#2196F3")
            ),
            selectedId = 1,
            onSelect = {},
            onManageCategories = {}
        )
    }
}
