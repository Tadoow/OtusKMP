package com.example.otuskmp

import platform.Foundation.NSDecimalNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterDecimalStyle

actual class DecimalFormat actual constructor(val pattern: String) {
    actual fun format(value: Double): String {
        val formatter = NSNumberFormatter().apply {
            numberStyle = NSNumberFormatterDecimalStyle
            positiveFormat = pattern
        }
        return formatter.stringFromNumber(NSDecimalNumber(value))!!
    }
}
