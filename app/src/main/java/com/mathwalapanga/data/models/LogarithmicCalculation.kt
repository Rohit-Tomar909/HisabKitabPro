package com.mathwalapanga.data.models

data class LogarithmicCalculation(
    val id: String,
    val value: Double,
    val base: Double,
    val result: Double,
    val timestamp: Long = System.currentTimeMillis()
)

