package com.xcodebn.pykot.functional

/**
 * Python-style zip function
 * zip(list1, list2) returns list of pairs
 */
fun <T, U> zip(list1: Iterable<T>, list2: Iterable<U>): List<Pair<T, U>> = list1.zip(list2)
fun <T, U, V> zip(list1: Iterable<T>, list2: Iterable<U>, list3: Iterable<V>): List<Triple<T, U, V>> {
    val iter1 = list1.iterator()
    val iter2 = list2.iterator()
    val iter3 = list3.iterator()
    val result = mutableListOf<Triple<T, U, V>>()

    while (iter1.hasNext() && iter2.hasNext() && iter3.hasNext()) {
        result.add(Triple(iter1.next(), iter2.next(), iter3.next()))
    }
    return result
}

/**
 * Python-style map function (more explicit than Kotlin's)
 */
fun <T, R> map(iterable: Iterable<T>, transform: (T) -> R): List<R> = iterable.map(transform)

/**
 * Python-style filter function (more explicit than Kotlin's)
 */
fun <T> filter(iterable: Iterable<T>, predicate: (T) -> Boolean): List<T> = iterable.filter(predicate)

/**
 * Python-style reduce function
 */
fun <T> reduce(iterable: Iterable<T>, operation: (T, T) -> T): T = iterable.reduce(operation)

/**
 * Python-style any/all functions (top-level)
 */
fun <T> any(iterable: Iterable<T>): Boolean = iterable.any()
fun <T> any(iterable: Iterable<T>, predicate: (T) -> Boolean): Boolean = iterable.any(predicate)

fun <T> all(iterable: Iterable<T>, predicate: (T) -> Boolean): Boolean = iterable.all(predicate)

/**
 * Python-style next function
 */
fun <T> next(iterator: Iterator<T>): T = iterator.next()
fun <T> next(iterator: Iterator<T>, default: T): T = if (iterator.hasNext()) iterator.next() else default

/**
 * Python-style iter function
 */
fun <T> iter(iterable: Iterable<T>): Iterator<T> = iterable.iterator()

/**
 * Python-style list comprehension helpers
 */
@JvmName("listcomp")
inline fun <T, R> Iterable<T>.listcomp(transform: (T) -> R): List<R> = this.map(transform)
@JvmName("listcompbool")

inline fun <T> Iterable<T>.listcomp(predicate: (T) -> Boolean): List<T> = this.filter(predicate)
inline fun <T, R> Iterable<T>.listcomp(
    predicate: (T) -> Boolean,
    transform: (T) -> R
): List<R> = this.filter(predicate).map(transform)