package com.example.otuskmp

import kotlin.js.Date
import kotlin.math.roundToLong

actual fun currentTimeMillis(): Long {
    return Date.now().roundToLong()
}
