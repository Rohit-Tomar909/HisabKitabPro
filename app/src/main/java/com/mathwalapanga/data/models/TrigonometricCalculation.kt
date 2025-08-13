package com.mathwalapanga.data.models

data class TrigonometricCalculation(
    val id: String,
    val function: String,
    val angle: Double,
    val angleUnit: AngleUnit,
    val result: Double,
    val timestamp: Long = System.currentTimeMillis()
)

enum class AngleUnit {
    DEGREES,
    RADIANS,
    GRADIANS
}

