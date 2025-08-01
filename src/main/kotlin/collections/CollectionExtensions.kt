package com.xcodebn.pykot.collections

/**
 * Python-style list multiplication
 * listOf(1, 2) * 3 becomes [1, 2, 1, 2, 1, 2]
 */
operator fun <T> List<T>.times(n: Int): List<T> {
    val result = mutableListOf<T>()
    repeat(n) { result.addAll(this) }
    return result
}

/**
 * Python-style negative indexing
 * list.at(-1) gets last element, list.at(-2) gets second-to-last, etc.
 */
fun <T> List<T>.at(index: Int): T {
    return if (index < 0) {
        this[this.size + index]
    } else {
        this[index]
    }
}

/**
 * Python-style list slicing
 * listOf(1,2,3,4,5)[1..3] becomes [2, 3, 4]
 */
operator fun <T> List<T>.get(range: IntRange): List<T> = this.slice(range)

/**
 * Python-style enumerate
 * listOf("a", "b").enumerate() becomes [(0, "a"), (1, "b")]
 */
fun <T> Iterable<T>.enumerate(): List<Pair<Int, T>> =
    this.mapIndexed { index, item -> index to item }

/**
 * Python-style list comprehension-like operations
 * numbers.where { it > 5 } (alias for filter)
 */
fun <T> Iterable<T>.where(predicate: (T) -> Boolean): List<T> = this.filter(predicate)

/**
 * Python-style append (for mutable lists)
 * list.append(item) instead of list.add(item)
 */
fun <T> MutableList<T>.append(item: T): Boolean = this.add(item)

/**
 * Python-style extend (for mutable lists)
 * list.extend(otherList) instead of list.addAll(otherList)
 */
fun <T> MutableList<T>.extend(items: Iterable<T>): Boolean = this.addAll(items)

/**
 * Python-style list methods
 */
fun <T> MutableList<T>.insert(index: Int, item: T) = this.add(index, item)
fun <T> MutableList<T>.pop(index: Int = this.size - 1): T = this.removeAt(index)
fun <T> MutableList<T>.remove(item: T): Boolean = this.remove(item)
fun <T> MutableList<T>.clear() = this.clear()

/**
 * Python-style list creation
 * list(1, 2, 3) creates [1, 2, 3]
 */
fun <T> list(vararg items: T): MutableList<T> = mutableListOf(*items)

/**
 * Python-style sorted function
 * sorted(listOf(3, 1, 2)) returns [1, 2, 3]
 */
fun <T : Comparable<T>> sorted(iterable: Iterable<T>): List<T> = iterable.sorted()
fun <T> sorted(iterable: Iterable<T>, comparator: Comparator<T>): List<T> = iterable.sortedWith(comparator)

/**
 * Python-style reversed function
 * reversed(listOf(1, 2, 3)) returns [3, 2, 1]
 */
fun <T> reversed(iterable: Iterable<T>): List<T> = iterable.reversed()