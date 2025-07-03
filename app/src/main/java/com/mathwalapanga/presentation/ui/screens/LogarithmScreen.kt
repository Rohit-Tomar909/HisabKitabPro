package com.mathwalapanga.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Calculate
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
import kotlin.math.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogarithmScreen() {
    var inputValue by remember { mutableStateOf("") }
    var selectedBase by remember { mutableStateOf("10") }
    var result by remember { mutableStateOf<Double?>(null) }

    val commonBases = listOf("e", "10", "2", "Custom")
    var customBase by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(AmberAccent.copy(alpha = 0.1f), WarmGray)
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
                        .background(AmberAccent.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Science,
                        contentDescription = "Logarithm",
                        tint = AmberAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "Logarithm Calculator",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Calculate logarithmic and exponential values",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkGray.copy(alpha = 0.7f)
                    )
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
                    onValueChange = { inputValue = it },
                    label = { Text("Value") },
                    placeholder = { Text("Enter a positive number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Base Selector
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
                    text = "Logarithm Base",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    commonBases.forEach { base ->
                        FilterChip(
                            onClick = { selectedBase = base },
                            label = { 
                                Text(
                                    when (base) {
                                        "e" -> "ln (e)"
                                        "10" -> "log₁₀"
                                        "2" -> "log₂"
                                        else -> base
                                    }
                                )
                            },
                            selected = selectedBase == base,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AmberAccent,
                                selectedLabelColor = PureWhite
                            )
                        )
                    }
                }
                
                if (selectedBase == "Custom") {
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = customBase,
                        onValueChange = { customBase = it },
                        label = { Text("Custom Base") },
                        placeholder = { Text("Enter base value") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Action Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val value = inputValue.toDoubleOrNull()
                    if (value != null && value > 0) {
                        result = calculateLogarithm(value, selectedBase, customBase)
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = AmberAccent)
            ) {
                Icon(
                    imageVector = Icons.Default.Calculate,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Calculate")
            }
            
            OutlinedButton(
                onClick = {
                    inputValue = ""
                    customBase = ""
                    result = null
                },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Clear")
            }
        }

        // Result Display
        result?.let { resultValue ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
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
                            val baseText = when (selectedBase) {
                                "e" -> "ln"
                                "10" -> "log₁₀"
                                "2" -> "log₂"
                                "Custom" -> "log₍${customBase}₎"
                                else -> "log₍${selectedBase}₎"
                            }
                            
                            Text(
                                text = "$baseText($inputValue)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkGray.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = String.format("%.6f", resultValue),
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

        // Logarithm Properties Reference
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = LightBlue),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Logarithm Properties",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepBlue,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                val properties = listOf(
                    "Product Rule" to "log(xy) = log(x) + log(y)",
                    "Quotient Rule" to "log(x/y) = log(x) - log(y)",
                    "Power Rule" to "log(xⁿ) = n·log(x)",
                    "Change of Base" to "logₐ(x) = log(x) / log(a)",
                    "Natural Log" to "ln(e) = 1, ln(1) = 0"
                )
                
                properties.forEach { (name, formula) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite.copy(alpha = 0.8f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = name,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = DeepBlue
                            )
                            Text(
                                text = formula,
                                style = MaterialTheme.typography.bodySmall,
                                color = DarkGray.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun calculateLogarithm(value: Double, base: String, customBase: String): Double {
    return when (base) {
        "e" -> ln(value)
        "10" -> log10(value)
        "2" -> log(value, 2.0)
        "Custom" -> {
            val baseValue = customBase.toDoubleOrNull()
            if (baseValue != null && baseValue > 0 && baseValue != 1.0) {
                log(value, baseValue)
            } else {
                Double.NaN
            }
        }
        else -> {
            val baseValue = base.toDoubleOrNull()
            if (baseValue != null && baseValue > 0 && baseValue != 1.0) {
                log(value, baseValue)
            } else {
                Double.NaN
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LogarithmScreenPreview() {
    MathWalaPangaTheme {
        LogarithmScreen()
    }
}

