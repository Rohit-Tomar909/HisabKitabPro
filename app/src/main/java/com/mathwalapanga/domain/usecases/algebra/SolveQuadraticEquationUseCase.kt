package com.mathwalapanga.domain.usecases.algebra

import com.mathwalapanga.data.models.Equation
import com.mathwalapanga.data.models.EquationType
import com.mathwalapanga.data.models.Solution
import com.mathwalapanga.data.models.SolutionFormat
import kotlin.math.pow
import kotlin.math.sqrt

class SolveQuadraticEquationUseCase {

    operator fun invoke(a: Double, b: Double, c: Double): Equation {
        val discriminant = b.pow(2) - 4 * a * c

        val solutions = mutableListOf<Solution>()

        if (discriminant > 0) {
            val root1 = (-b + sqrt(discriminant)) / (2 * a)
            val root2 = (-b - sqrt(discriminant)) / (2 * a)
            solutions.add(Solution(root1.toString()))
            solutions.add(Solution(root2.toString()))
        } else if (discriminant == 0.0) {
            val root = -b / (2 * a)
            solutions.add(Solution(root.toString()))
        } else {
            val realPart = -b / (2 * a)
            val imaginaryPart = sqrt(-discriminant) / (2 * a)
            solutions.add(Solution("$realPart + ${imaginaryPart}i", SolutionFormat.COMPLEX))
            solutions.add(Solution("$realPart - ${imaginaryPart}i", SolutionFormat.COMPLEX))
        }

        return Equation(
            id = "quadratic_equation_${System.currentTimeMillis()}",
            expression = "${a}x^2 + ${b}x + ${c} = 0",
            type = EquationType.QUADRATIC,
            solutions = solutions
        )
    }
}

