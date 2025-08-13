package com.mathwalapanga.data.models

enum class EquationType {
    LINEAR,
    QUADRATIC,
    CUBIC,
    POLYNOMIAL,
    SYSTEM_OF_EQUATIONS
}

data class Equation(
    val id: String,
    val expression: String,
    val type: EquationType,
    val variables: List<Variable> = emptyList(),
    val solutions: List<Solution> = emptyList(),
    val timestamp: Long = System.currentTimeMillis()
)

data class Variable(
    val name: String,
    val value: Double? = null
)

data class Solution(
    val value: String,
    val format: SolutionFormat = SolutionFormat.DECIMAL
)

enum class SolutionFormat {
    DECIMAL,
    FRACTION,
    RADICAL,
    COMPLEX
}

