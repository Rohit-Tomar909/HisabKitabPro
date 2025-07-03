package com.mathwalapanga.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Functions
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
fun TrigonometryScreen() {
    var selectedFunction by remember { mutableStateOf("sin") }
    var angleValue by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf("Degrees") }
    var result by remember { mutableStateOf<Double?>(null) }

    val trigFunctions = listOf("sin", "cos", "tan", "csc", "sec", "cot")
    val angleUnits = listOf("Degrees", "Radians", "Gradians")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(IndigoAccent.copy(alpha = 0.1f), WarmGray)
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
                        .background(IndigoAccent.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Functions,
                        contentDescription = "Trigonometry",
                        tint = IndigoAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "Trigonometry Calculator",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Calculate trigonometric functions",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkGray.copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Function Selector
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
                    text = "Trigonometric Function",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    trigFunctions.chunked(3).forEach { row ->
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            row.forEach { function ->
                                FilterChip(
                                    onClick = { selectedFunction = function },
                                    label = { Text(function) },
                                    selected = selectedFunction == function,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = IndigoAccent,
                                        selectedLabelColor = PureWhite
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }
        }

        // Angle Input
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
                    text = "Angle Input",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                OutlinedTextField(
                    value = angleValue,
                    onValueChange = { angleValue = it },
                    label = { Text("Angle") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                )
                
                Text(
                    text = "Unit",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    angleUnits.forEach { unit ->
                        FilterChip(
                            onClick = { selectedUnit = unit },
                            label = { Text(unit) },
                            selected = selectedUnit == unit,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = IndigoAccent,
                                selectedLabelColor = PureWhite
                            )
                        )
                    }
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
                    val angle = angleValue.toDoubleOrNull()
                    if (angle != null) {
                        result = calculateTrigFunction(selectedFunction, angle, selectedUnit)
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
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
                    angleValue = ""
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
                                text = "$selectedFunction($angleValue° $selectedUnit)",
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

        // Quick Reference
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            colors = CardDefaults.cardColors(containerColor = LightBlue),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Quick Reference",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepBlue,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                val commonAngles = listOf(
                    "0°" to "sin=0, cos=1, tan=0",
                    "30°" to "sin=0.5, cos=0.866, tan=0.577",
                    "45°" to "sin=0.707, cos=0.707, tan=1",
                    "60°" to "sin=0.866, cos=0.5, tan=1.732",
                    "90°" to "sin=1, cos=0, tan=∞"
                )
                
                commonAngles.forEach { (angle, values) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = angle,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = DeepBlue
                        )
                        Text(
                            text = values,
                            style = MaterialTheme.typography.bodySmall,
                            color = DarkGray.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }
    }
}

private fun calculateTrigFunction(function: String, angle: Double, unit: String): Double {
    val angleInRadians = when (unit) {
        "Degrees" -> Math.toRadians(angle)
        "Radians" -> angle
        "Gradians" -> angle * (PI / 200.0)
        else -> angle
    }
    
    return when (function) {
        "sin" -> sin(angleInRadians)
        "cos" -> cos(angleInRadians)
        "tan" -> tan(angleInRadians)
        "csc" -> 1.0 / sin(angleInRadians)
        "sec" -> 1.0 / cos(angleInRadians)
        "cot" -> 1.0 / tan(angleInRadians)
        else -> 0.0
    }
}

@Preview(showBackground = true)
@Composable
fun TrigonometryScreenPreview() {
    MathWalaPangaTheme {
        TrigonometryScreen()
    }
}

