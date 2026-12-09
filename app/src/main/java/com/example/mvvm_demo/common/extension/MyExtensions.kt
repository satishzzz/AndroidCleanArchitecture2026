package com.example.mvvm_demo.common.extension

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper

/**
 * Extension function to convert a string to uppercase.
 *
 * Responsibilities:
 * - Converts the invoking string to its uppercase form.
 *
 * @return The uppercase representation of the string.
 */
fun String.uppercaseText(): String {
    return this.uppercase()
}

/**
 * Extension function to safely convert a string to an integer.
 *
 * Responsibilities:
 * - Parses the string to an integer or returns 0 if the string is null or not a valid integer.
 *
 * @return The integer representation of the string or 0 if parsing fails.
 */
fun String.toIntOrZero(): Int {
    return this.toIntOrNull() ?: 0
}