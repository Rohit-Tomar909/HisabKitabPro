package com.mathwalapanga.domain.usecases.logarithm

import com.mathwalapanga.data.models.LogarithmicCalculation
import kotlin.math.log
import kotlin.math.log10
import kotlin.math.ln

class CalculateLogarithmUseCase {

    operator fun invoke(value: Double, base: Double): LogarithmicCalculation {
        val result = when (base) {
            10.0 -> log10(value)
            Math.E -> ln(value)
            2.0 -> log(value, 2.0)
            else -> log(value, base)
        }

        return LogarithmicCalculation(
            id = "log_calc_${System.currentTimeMillis()}",
            value = value,
            base = base,
            result = result
        )
    }
}

