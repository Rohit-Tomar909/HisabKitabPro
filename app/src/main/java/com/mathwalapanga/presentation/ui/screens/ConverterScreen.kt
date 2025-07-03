package com.mathwalapanga.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mathwalapanga.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterScreen() {
    var selectedCategory by remember { mutableStateOf("Length") }
    var inputValue by remember { mutableStateOf("") }
    var fromUnit by remember { mutableStateOf("m") }
    var toUnit by remember { mutableStateOf("ft") }
    var result by remember { mutableStateOf<Double?>(null) }

    val categories = listOf("Length", "Area")
    
    val lengthUnits = mapOf(
        "mm" to "Millimeter",
        "cm" to "Centimeter", 
        "m" to "Meter",
        "km" to "Kilometer",
        "in" to "Inch",
        "ft" to "Foot",
        "yd" to "Yard",
        "mi" to "Mile"
    )
    
    val areaUnits = mapOf(
        "mm²" to "Square Millimeter",
        "cm²" to "Square Centimeter",
        "m²" to "Square Meter",
        "km²" to "Square Kilometer",
        "in²" to "Square Inch",
        "ft²" to "Square Foot",
        "yd²" to "Square Yard",
        "mi²" to "Square Mile"
    )

    val currentUnits = when (selectedCategory) {
        "Length" -> lengthUnits
        "Area" -> areaUnits
        else -> lengthUnits
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CyanAccent.copy(alpha = 0.1f), WarmGray)
                )
            )
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CyanAccent.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.SwapHoriz,
                        contentDescription = "Converter",
                        tint = CyanAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "Unit Converter",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Convert between different units",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkGray.copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Category Selector
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->
                        FilterChip(
                            onClick = { 
                                selectedCategory = category
                                // Reset units when category changes
                                when (category) {
                                    "Length" -> {
                                        fromUnit = "m"
                                        toUnit = "ft"
                                    }
                                    "Area" -> {
                                        fromUnit = "m²"
                                        toUnit = "ft²"
                                    }
                                }
                                result = null
                            },
                            label = { Text(category) },
                            selected = selectedCategory == category,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CyanAccent,
                                selectedLabelColor = PureWhite
                            )
                        )
                    }
                }
            }
        }

        // Input Value
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Input Value",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                OutlinedTextField(
                    value = inputValue,
                    onValueChange = { 
                        inputValue = it
                        // Auto-calculate on input change
                        val value = it.toDoubleOrNull()
                        if (value != null) {
                            result = convertUnits(value, fromUnit, toUnit, selectedCategory)
                        } else {
                            result = null
                        }
                    },
                    label = { Text("Value") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Unit Selection
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Units",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // From Unit
                    ExposedDropdownMenuBox(
                        expanded = false,
                        onExpandedChange = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        var fromExpanded by remember { mutableStateOf(false) }
                        
                        ExposedDropdownMenuBox(
                            expanded = fromExpanded,
                            onExpandedChange = { fromExpanded = !fromExpanded }
                        ) {
                            OutlinedTextField(
                                value = "${currentUnits[fromUnit]} ($fromUnit)",
                                onValueChange = { },
                                readOnly = true,
                                label = { Text("From") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = fromExpanded) },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            )
                            
                            ExposedDropdownMenu(
                                expanded = fromExpanded,
                                onDismissRequest = { fromExpanded = false }
                            ) {
                                currentUnits.forEach { (symbol, name) ->
                                    DropdownMenuItem(
                                        text = { Text("$name ($symbol)") },
                                        onClick = {
                                            fromUnit = symbol
                                            fromExpanded = false
                                            // Recalculate
                                            val value = inputValue.toDoubleOrNull()
                                            if (value != null) {
                                                result = convertUnits(value, fromUnit, toUnit, selectedCategory)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                    
                    // Swap Button
                    IconButton(
                        onClick = {
                            val temp = fromUnit
                            fromUnit = toUnit
                            toUnit = temp
                            // Recalculate
                            val value = inputValue.toDoubleOrNull()
                            if (value != null) {
                                result = convertUnits(value, fromUnit, toUnit, selectedCategory)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.SwapVert,
                            contentDescription = "Swap units",
                            tint = CyanAccent
                        )
                    }
                    
                    // To Unit
                    ExposedDropdownMenuBox(
                        expanded = false,
                        onExpandedChange = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        var toExpanded by remember { mutableStateOf(false) }
                        
                        ExposedDropdownMenuBox(
                            expanded = toExpanded,
                            onExpandedChange = { toExpanded = !toExpanded }
                        ) {
                            OutlinedTextField(
                                value = "${currentUnits[toUnit]} ($toUnit)",
                                onValueChange = { },
                                readOnly = true,
                                label = { Text("To") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = toExpanded) },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            )
                            
                            ExposedDropdownMenu(
                                expanded = toExpanded,
                                onDismissRequest = { toExpanded = false }
                            ) {
                                currentUnits.forEach { (symbol, name) ->
                                    DropdownMenuItem(
                                        text = { Text("$name ($symbol)") },
                                        onClick = {
                                            toUnit = symbol
                                            toExpanded = false
                                            // Recalculate
                                            val value = inputValue.toDoubleOrNull()
                                            if (value != null) {
                                                result = convertUnits(value, fromUnit, toUnit, selectedCategory)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Clear Button
        OutlinedButton(
            onClick = {
                inputValue = ""
                result = null
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Clear,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Clear")
        }

        // Result Display
        result?.let { resultValue ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = EmeraldGreen.copy(alpha = 0.1f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Result",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = EmeraldGreen,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "$inputValue $fromUnit =",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkGray.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${String.format("%.6f", resultValue)} $toUnit",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = DarkGray,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun convertUnits(value: Double, fromUnit: String, toUnit: String, category: String): Double {
    return when (category) {
        "Length" -> convertLength(value, fromUnit, toUnit)
        "Area" -> convertArea(value, fromUnit, toUnit)
        else -> value
    }
}

private fun convertLength(value: Double, fromUnit: String, toUnit: String): Double {
    // Convert to meters first
    val valueInMeters = when (fromUnit) {
        "mm" -> value * 0.001
        "cm" -> value * 0.01
        "m" -> value
        "km" -> value * 1000.0
        "in" -> value * 0.0254
        "ft" -> value * 0.3048
        "yd" -> value * 0.9144
        "mi" -> value * 1609.34
        else -> value
    }
    
    // Convert from meters to target unit
    return when (toUnit) {
        "mm" -> valueInMeters / 0.001
        "cm" -> valueInMeters / 0.01
        "m" -> valueInMeters
        "km" -> valueInMeters / 1000.0
        "in" -> valueInMeters / 0.0254
        "ft" -> valueInMeters / 0.3048
        "yd" -> valueInMeters / 0.9144
        "mi" -> valueInMeters / 1609.34
        else -> valueInMeters
    }
}

private fun convertArea(value: Double, fromUnit: String, toUnit: String): Double {
    // Convert to square meters first
    val valueInSquareMeters = when (fromUnit) {
        "mm²" -> value * 0.000001
        "cm²" -> value * 0.0001
        "m²" -> value
        "km²" -> value * 1000000.0
        "in²" -> value * 0.00064516
        "ft²" -> value * 0.092903
        "yd²" -> value * 0.836127
        "mi²" -> value * 2589988.11
        else -> value
    }
    
    // Convert from square meters to target unit
    return when (toUnit) {
        "mm²" -> valueInSquareMeters / 0.000001
        "cm²" -> valueInSquareMeters / 0.0001
        "m²" -> valueInSquareMeters
        "km²" -> valueInSquareMeters / 1000000.0
        "in²" -> valueInSquareMeters / 0.00064516
        "ft²" -> valueInSquareMeters / 0.092903
        "yd²" -> valueInSquareMeters / 0.836127
        "mi²" -> valueInSquareMeters / 2589988.11
        else -> valueInSquareMeters
    }
}

@Preview(showBackground = true)
@Composable
fun ConverterScreenPreview() {
    MathWalaPangaTheme {
        ConverterScreen()
    }
}

