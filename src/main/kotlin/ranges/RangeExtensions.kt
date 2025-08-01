package com.xcodebn.pykot.ranges

/**
 * Python-style range function
 * range(5) becomes 0..4
 * range(2, 8) becomes 2..7
 * range(1, 10, 2) becomes [1, 3, 5, 7, 9]
 */
fun range(stop: Int): IntRange = 0 until stop

fun range(start: Int, stop: Int): IntRange = start until stop

fun range(start: Int, stop: Int, step: Int): List<Int> {
    val result = mutableListOf<Int>()
    var current = start
    when {
        step > 0 -> {
            while (current < stop) {
                result.add(current)
                current += step
            }
        }
        step < 0 -> {
            while (current > stop) {
                result.add(current)
                current += step
            }
        }
        else -> throw IllegalArgumentException("Step cannot be zero")
    }
    return result
}

/**
 * Python-style xrange (lazy range)
 * xrange(1000000) doesn't create a huge list immediately
 */
fun xrange(stop: Int): IntProgression = 0 until stop
fun xrange(start: Int, stop: Int): IntProgression = start until stop
fun xrange(start: Int, stop: Int, step: Int): IntProgression = start until stop step step

/**
 * Convert range to list (like Python's list(range(...)))
 */
fun IntRange.toList(): List<Int> = this.toList()
fun IntProgression.toList(): List<Int> = this.toList()