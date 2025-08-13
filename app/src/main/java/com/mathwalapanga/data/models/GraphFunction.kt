package com.mathwalapanga.data.models

import androidx.compose.ui.graphics.Color

data class GraphFunction(
    val id: String,
    val expression: String,
    val color: Color,
    val timestamp: Long = System.currentTimeMillis()
)

data class PlotPoint(
    val x: Double,
    val y: Double
)

