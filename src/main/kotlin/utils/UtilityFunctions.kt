package com.xcodebn.pykot.utils

/**
 * Python-style len function
 */
fun len(str: String): Int = str.length
fun <T> len(list: List<T>): Int = list.size
fun <T> len(array: Array<T>): Int = array.size
fun <K, V> len(map: Map<K, V>): Int = map.size
fun len(range: IntRange): Int = range.count()

/**
 * Python-style type function
 */
fun type(obj: Any?): String = obj?.javaClass?.simpleName ?: "NoneType"

/**
 * Python-style print with custom separator and ending
 */
fun print(vararg items: Any?, sep: String = " ", end: String = "\n") {
    val output = items.joinToString(sep) { it?.toString() ?: "None" }
    kotlin.io.print(output + end)
}

/**
 * Python-style isinstance function
 */
inline fun <reified T> isinstance(obj: Any?): Boolean = obj is T

/**
 * Python-style bool function
 */
fun bool(obj: Any?): Boolean = when (obj) {
    null -> false
    is Boolean -> obj
    is String -> obj.isNotEmpty()
    is Number -> obj.toDouble() != 0.0
    is Collection<*> -> obj.isNotEmpty()
    is Map<*, *> -> obj.isNotEmpty()
    is Array<*> -> obj.isNotEmpty()
    else -> true
}

/**
 * Python-style str function
 */
fun str(obj: Any?): String = obj?.toString() ?: "None"

/**
 * Python-style int function
 */
fun int(obj: Any?): Int = when (obj) {
    is Number -> obj.toInt()
    is String -> obj.toIntOrNull() ?: throw NumberFormatException("Invalid literal for int(): $obj")
    is Boolean -> if (obj) 1 else 0
    else -> throw IllegalArgumentException("int() argument must be a string, a bytes-like object or a number, not '${type(obj)}'")
}

/**
 * Python-style float function
 */
fun float(obj: Any?): Double = when (obj) {
    is Number -> obj.toDouble()
    is String -> obj.toDoubleOrNull() ?: throw NumberFormatException("Invalid literal for float(): $obj")
    is Boolean -> if (obj) 1.0 else 0.0
    else -> throw IllegalArgumentException("float() argument must be a string or a number, not '${type(obj)}'")
}

/**
 * Python-style id function (object hash code)
 */
fun id(obj: Any?): Int = obj?.hashCode() ?: 0

/**
 * Python-style dir function (simplified - shows available methods)
 */
fun dir(obj: Any?): List<String> {
    return obj?.javaClass?.methods?.map { it.name }?.distinct()?.sorted() ?: emptyList()
}