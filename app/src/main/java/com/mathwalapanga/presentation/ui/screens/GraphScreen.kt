package com.mathwalapanga.presentation.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mathwalapanga.ui.theme.*
import kotlin.math.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraphScreen() {
    var functionExpression by remember { mutableStateOf("x^2") }
    var xMin by remember { mutableStateOf("-10") }
    var xMax by remember { mutableStateOf("10") }
    var yMin by remember { mutableStateOf("-10") }
    var yMax by remember { mutableStateOf("10") }
    var plotPoints by remember { mutableStateOf<List<Pair<Double, Double>>>(emptyList()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(TealAccent.copy(alpha = 0.1f), WarmGray)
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
                        .background(TealAccent.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ShowChart,
                        contentDescription = "Graph",
                        tint = TealAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "Graph Plotter",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Visualize mathematical functions",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkGray.copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Function Input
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
                    text = "Function",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                OutlinedTextField(
                    value = functionExpression,
                    onValueChange = { functionExpression = it },
                    label = { Text("f(x) = ") },
                    placeholder = { Text("x^2, sin(x), log(x), etc.") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Range Settings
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
                    text = "Graph Range",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = xMin,
                        onValueChange = { xMin = it },
                        label = { Text("X Min") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = xMax,
                        onValueChange = { xMax = it },
                        label = { Text("X Max") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = yMin,
                        onValueChange = { yMin = it },
                        label = { Text("Y Min") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = yMax,
                        onValueChange = { yMax = it },
                        label = { Text("Y Max") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Plot Button
        Button(
            onClick = {
                // TODO: Implement actual function plotting
                plotPoints = generateSamplePoints(functionExpression)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealAccent)
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Plot Graph")
        }

        // Graph Canvas
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            GraphCanvas(
                points = plotPoints,
                xMin = xMin.toDoubleOrNull() ?: -10.0,
                xMax = xMax.toDoubleOrNull() ?: 10.0,
                yMin = yMin.toDoubleOrNull() ?: -10.0,
                yMax = yMax.toDoubleOrNull() ?: 10.0,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun GraphCanvas(
    points: List<Pair<Double, Double>>,
    xMin: Double,
    xMax: Double,
    yMin: Double,
    yMax: Double,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.padding(16.dp)) {
        val width = size.width
        val height = size.height
        
        // Draw grid
        drawGrid(width, height, xMin, xMax, yMin, yMax)
        
        // Draw axes
        drawAxes(width, height, xMin, xMax, yMin, yMax)
        
        // Draw function
        if (points.isNotEmpty()) {
            drawFunction(points, width, height, xMin, xMax, yMin, yMax)
        }
    }
}

private fun DrawScope.drawGrid(
    width: Float,
    height: Float,
    xMin: Double,
    xMax: Double,
    yMin: Double,
    yMax: Double
) {
    val gridColor = Color.Gray.copy(alpha = 0.3f)
    val gridStroke = Stroke(width = 1.dp.toPx())
    
    // Vertical grid lines
    for (i in 0..10) {
        val x = width * i / 10f
        drawLine(
            color = gridColor,
            start = Offset(x, 0f),
            end = Offset(x, height),
            strokeWidth = gridStroke.width
        )
    }
    
    // Horizontal grid lines
    for (i in 0..10) {
        val y = height * i / 10f
        drawLine(
            color = gridColor,
            start = Offset(0f, y),
            end = Offset(width, y),
            strokeWidth = gridStroke.width
        )
    }
}

private fun DrawScope.drawAxes(
    width: Float,
    height: Float,
    xMin: Double,
    xMax: Double,
    yMin: Double,
    yMax: Double
) {
    val axisColor = Color.Black
    val axisStroke = Stroke(width = 2.dp.toPx())
    
    // X-axis (y = 0)
    val yZero = height - (0 - yMin) * height / (yMax - yMin)
    if (yZero >= 0 && yZero <= height) {
        drawLine(
            color = axisColor,
            start = Offset(0f, yZero.toFloat()),
            end = Offset(width, yZero.toFloat()),
            strokeWidth = axisStroke.width
        )
    }
    
    // Y-axis (x = 0)
    val xZero = (0 - xMin) * width / (xMax - xMin)
    if (xZero >= 0 && xZero <= width) {
        drawLine(
            color = axisColor,
            start = Offset(xZero.toFloat(), 0f),
            end = Offset(xZero.toFloat(), height),
            strokeWidth = axisStroke.width
        )
    }
}

private fun DrawScope.drawFunction(
    points: List<Pair<Double, Double>>,
    width: Float,
    height: Float,
    xMin: Double,
    xMax: Double,
    yMin: Double,
    yMax: Double
) {
    if (points.size < 2) return
    
    val path = Path()
    val functionColor = TealAccent
    val functionStroke = Stroke(width = 3.dp.toPx())
    
    points.forEachIndexed { index, (x, y) ->
        val screenX = ((x - xMin) / (xMax - xMin) * width).toFloat()
        val screenY = (height - (y - yMin) / (yMax - yMin) * height).toFloat()
        
        if (index == 0) {
            path.moveTo(screenX, screenY)
        } else {
            path.lineTo(screenX, screenY)
        }
    }
    
    drawPath(
        path = path,
        color = functionColor,
        style = functionStroke
    )
}

private fun generateSamplePoints(expression: String): List<Pair<Double, Double>> {
    // Simple sample function generation for demo
    return (-100..100).map { i ->
        val x = i / 10.0
        val y = when {
            expression.contains("x^2") -> x * x
            expression.contains("sin") -> sin(x)
            expression.contains("cos") -> cos(x)
            expression.contains("tan") -> tan(x)
            expression.contains("log") -> if (x > 0) ln(x) else Double.NaN
            else -> x // linear function as default
        }
        x to y
    }.filter { !it.second.isNaN() && it.second.isFinite() }
}

@Preview(showBackground = true)
@Composable
fun GraphScreenPreview() {
    MathWalaPangaTheme {
        GraphScreen()
    }
}

