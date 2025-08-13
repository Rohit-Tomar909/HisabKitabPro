package com.mathwalapanga.data.models

data class UnitConversion(
    val id: String,
    val inputValue: Double,
    val inputUnit: String,
    val outputValue: Double,
    val outputUnit: String,
    val category: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class Unit(val name: String, val symbol: String, val category: String, val conversionFactor: Double)

