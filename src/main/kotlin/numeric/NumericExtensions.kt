package com.xcodebn.pykot.numeric

import kotlin.math.*
import kotlin.math.pow as mathPow

/**
 * Python-style power operator
 * 2 pow 3 becomes 8
 */
infix fun Int.pow(exponent: Int): Int = this.toDouble().mathPow( exponent.toDouble()).toInt()
infix fun Long.pow(exponent: Int): Long = this.toDouble().mathPow( exponent.toDouble()).toLong()
infix fun Float.pow(exponent: Float): Float = this.mathPow(exponent)
infix fun Double.pow(exponent: Double): Double = this.mathPow(exponent)

/**
 * Python-style abs function (top-level)
 */
fun abs(n: Int): Int = kotlin.math.abs(n)
fun abs(n: Long): Long = kotlin.math.abs(n)
fun abs(n: Float): Float = kotlin.math.abs(n)
fun abs(n: Double): Double = kotlin.math.abs(n)

/**
 * Python-style min/max for multiple values
 */
fun min(vararg values: Int): Int = values.minOrNull() ?: throw IllegalArgumentException("No values provided")
fun min(vararg values: Long): Long = values.minOrNull() ?: throw IllegalArgumentException("No values provided")
fun min(vararg values: Float): Float = values.minOrNull() ?: throw IllegalArgumentException("No values provided")
fun min(vararg values: Double): Double = values.minOrNull() ?: throw IllegalArgumentException("No values provided")

fun max(vararg values: Int): Int = values.maxOrNull() ?: throw IllegalArgumentException("No values provided")
fun max(vararg values: Long): Long = values.maxOrNull() ?: throw IllegalArgumentException("No values provided")
fun max(vararg values: Float): Float = values.maxOrNull() ?: throw IllegalArgumentException("No values provided")
fun max(vararg values: Double): Double = values.maxOrNull() ?: throw IllegalArgumentException("No values provided")

/**
 * Python-style round function
 */
fun round(n: Double, digits: Int = 0): Double {
    val factor = 10.0.pow(digits.toDouble())
    return kotlin.math.round(n * factor) / factor
}

fun round(n: Float, digits: Int = 0): Float = round(n.toDouble(), digits).toFloat()

/**
 * Python-style sum function
 */
fun sum(iterable: Iterable<Int>): Int = iterable.sum()
fun sum(iterable: Iterable<Long>): Long = iterable.sum()
fun sum(iterable: Iterable<Float>): Float = iterable.sum()
fun sum(iterable: Iterable<Double>): Double = iterable.sum()

/**
 * Python-style divmod function
 * divmod(7, 3) returns Pair(2, 1) meaning 7 = 2*3 + 1
 */
fun divmod(a: Int, b: Int): Pair<Int, Int> = Pair(a / b, a % b)
fun divmod(a: Long, b: Long): Pair<Long, Long> = Pair(a / b, a % b)

/**
 * Python-style mathematical constants
 */
const val PI = kotlin.math.PI
const val E = kotlin.math.E