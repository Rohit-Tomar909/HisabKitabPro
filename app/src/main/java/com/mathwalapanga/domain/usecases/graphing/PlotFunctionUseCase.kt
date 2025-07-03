package com.mathwalapanga.domain.usecases.graphing

import com.mathwalapanga.data.models.PlotPoint
import net.objecthunter.exp4j.ExpressionBuilder

class PlotFunctionUseCase {

    operator fun invoke(expression: String, xMin: Double, xMax: Double, step: Double): List<PlotPoint> {
        val expressionBuilder = ExpressionBuilder(expression)
            .variables("x")
            .build()

        val points = mutableListOf<PlotPoint>()
        var x = xMin
        while (x <= xMax) {
            try {
                expressionBuilder.setVariable("x", x)
                val y = expressionBuilder.evaluate()
                if (y.isFinite()) { // Check for valid numbers (not NaN or Infinity)
                    points.add(PlotPoint(x, y))
                }
            } catch (e: Exception) {
                // Handle parsing or evaluation errors for specific x values
                // For example, log the error or skip the point
            }
            x += step
        }
        return points
    }
}

