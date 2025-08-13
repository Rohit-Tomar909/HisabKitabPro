package com.mathwalapanga.domain.usecases.trigonometry

import com.mathwalapanga.data.models.AngleUnit
import com.mathwalapanga.data.models.TrigonometricCalculation
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.tan
import kotlin.math.PI

class CalculateTrigonometricFunctionUseCase {

    operator fun invoke(function: String, angle: Double, unit: AngleUnit): TrigonometricCalculation {
        val angleInRadians = when (unit) {
            AngleUnit.DEGREES -> Math.toRadians(angle)
            AngleUnit.RADIANS -> angle
            AngleUnit.GRADIANS -> angle * (PI / 200.0)
        }

        val result = when (function.lowercase()) {
            "sin" -> sin(angleInRadians)
            "cos" -> cos(angleInRadians)
            "tan" -> tan(angleInRadians)
            else -> throw IllegalArgumentException("Unsupported trigonometric function: $function")
        }

        return TrigonometricCalculation(
            id = "trig_calc_${System.currentTimeMillis()}",
            function = function,
            angle = angle,
            angleUnit = unit,
            result = result
        )
    }
}

