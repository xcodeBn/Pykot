package com.xcodebn.pykot.maps

/**
 * Python-style dictionary get with default
 * map.get("key", "default") returns value or default
 */
fun <K, V> Map<K, V>.get(key: K, default: V): V = this.getOrDefault(key, default)

/**
 * Python-style dictionary access properties
 * Note: Kotlin already has these, but for Python-style consistency
 */
val <K, V> Map<K, V>.keys: Set<K> get() = this.keys
val <K, V> Map<K, V>.values: Collection<V> get() = this.values
val <K, V> Map<K, V>.items: Set<Map.Entry<K, V>> get() = this.entries

/**
 * Python-style dictionary methods
 */
fun <K, V> MutableMap<K, V>.pop(key: K): V? = this.remove(key)
fun <K, V> MutableMap<K, V>.pop(key: K, default: V): V = this.remove(key) ?: default

fun <K, V> MutableMap<K, V>.update(other: Map<K, V>) = this.putAll(other)
fun <K, V> MutableMap<K, V>.clear() = this.clear()

/**
 * Python-style dictionary creation
 * dict("a" to 1, "b" to 2) creates mutable map
 */
fun <K, V> dict(vararg pairs: Pair<K, V>): MutableMap<K, V> = mutableMapOf(*pairs)

/**
 * Python-style membership test for maps
 * "key" in map returns true if key exists
 */
infix fun <K, V> K.`in`(map: Map<K, V>): Boolean = map.containsKey(this)

/**
 * Python-style setdefault
 * map.setdefault("key", "default") returns existing value or sets and returns default
 */
fun <K, V> MutableMap<K, V>.setdefault(key: K, default: V): V {
    return if (this.containsKey(key)) {
        this[key]!!
    } else {
        this[key] = default
        default
    }
}