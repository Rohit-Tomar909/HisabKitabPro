package com.mathwalapanga.domain.usecases.algebra

import com.mathwalapanga.data.models.Equation
import com.mathwalapanga.data.models.EquationType
import com.mathwalapanga.data.models.Solution

class SolveLinearEquationUseCase {

    operator fun invoke(a: Double, b: Double): Equation {
        val solutionValue = if (a != 0.0) -b / a else Double.NaN
        val solutions = if (!solutionValue.isNaN()) listOf(Solution(solutionValue.toString())) else emptyList()

        return Equation(
            id = "linear_equation_${System.currentTimeMillis()}",
            expression = "${a}x + ${b} = 0",
            type = EquationType.LINEAR,
            solutions = solutions
        )
    }
}

