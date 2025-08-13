package com.mathwalapanga.domain.usecases.algebra

import com.mathwalapanga.data.models.Equation
import com.mathwalapanga.data.models.EquationType
import com.mathwalapanga.data.models.Solution
import org.apache.commons.math3.complex.Complex
import org.apache.commons.math3.analysis.solvers.LaguerreSolver

class SolveCubicEquationUseCase {

    operator fun invoke(a: Double, b: Double, c: Double, d: Double): Equation {
        val coefficients = doubleArrayOf(d, c, b, a) // Coefficients in ascending order of power
        val solver = LaguerreSolver()
        val complexSolutions: Array<Complex> = solver.solveAllComplex(coefficients, 0.0)

        val solutions = complexSolutions.map { complex ->
            if (complex.imaginary == 0.0) {
                Solution(complex.real.toString())
            } else {
                Solution(complex.toString(), com.mathwalapanga.data.models.SolutionFormat.COMPLEX)
            }
        }

        return Equation(
            id = "cubic_equation_${System.currentTimeMillis()}",
            expression = "${a}x^3 + ${b}x^2 + ${c}x + ${d} = 0",
            type = EquationType.CUBIC,
            solutions = solutions
        )
    }
}

