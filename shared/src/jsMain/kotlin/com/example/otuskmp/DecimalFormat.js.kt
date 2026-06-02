package com.example.otuskmp

actual class DecimalFormat actual constructor(private val pattern: String) {
    actual fun format(value: Double): String {
        val fractionDigits = pattern.substringAfter('.', "").length
        return value.asDynamic().toFixed(fractionDigits) as String
    }
}
