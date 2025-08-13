package com.mathwalapanga.domain.usecases.converter

import com.mathwalapanga.data.models.Unit
import com.mathwalapanga.data.models.UnitConversion

class ConvertLengthUseCase {

    private val lengthUnits = listOf(
        Unit("Millimeter", "mm", "Length", 0.001),
        Unit("Centimeter", "cm", "Length", 0.01),
        Unit("Meter", "m", "Length", 1.0),
        Unit("Kilometer", "km", "Length", 1000.0),
        Unit("Inch", "in", "Length", 0.0254),
        Unit("Foot", "ft", "Length", 0.3048),
        Unit("Yard", "yd", "Length", 0.9144),
        Unit("Mile", "mi", "Length", 1609.34),
        Unit("Nautical Mile", "nmi", "Length", 1852.0)
    )

    operator fun invoke(value: Double, fromUnitSymbol: String, toUnitSymbol: String): UnitConversion {
        val fromUnit = lengthUnits.find { it.symbol == fromUnitSymbol } ?: throw IllegalArgumentException("Invalid fromUnitSymbol")
        val toUnit = lengthUnits.find { it.symbol == toUnitSymbol } ?: throw IllegalArgumentException("Invalid toUnitSymbol")

        val valueInMeters = value * fromUnit.conversionFactor
        val convertedValue = valueInMeters / toUnit.conversionFactor

        return UnitConversion(
            id = "length_conversion_${System.currentTimeMillis()}",
            inputValue = value,
            inputUnit = fromUnitSymbol,
            outputValue = convertedValue,
            outputUnit = toUnitSymbol,
            category = "Length"
        )
    }
}

