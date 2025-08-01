package com.xcodebn.pykot.strings



/**
 * Python-style string multiplication
 * "=" * 5 becomes "====="
 */
operator fun String.times(n: Int): String = this.repeat(n)

/**
 * Python-style string formatting
 * "Hello {0}!".format("World") becomes "Hello World!"
 */
fun String.format(vararg args: Any?): String {
    var result = this
    args.forEachIndexed { index, arg ->
        result = result.replace("{$index}", arg.toString())
    }
    return result
}

/**
 * Python-style string membership test
 * "world" in "hello world" returns true
 */
infix fun String.`in`(other: String): Boolean = other.contains(this)

/**
 * Python-style string splitting with default whitespace
 * "a b c".split() becomes ["a", "b", "c"]
 */
fun String.split(): List<String> = this.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }

/**
 * Python-style string joining
 * listOf("a", "b", "c").join(",") becomes "a,b,c"
 */
fun <T> Iterable<T>.join(separator: String = ""): String = this.joinToString(separator)

/**
 * Python-style string strip (trim)
 * " hello ".strip() becomes "hello"
 */
fun String.strip(): String = this.trim()

/**
 * Python-style string startswith/endswith
 * "hello".startswith("he") returns true
 */
fun String.startswith(prefix: String): Boolean = this.startsWith(prefix)
fun String.endswith(suffix: String): Boolean = this.endsWith(suffix)

/**
 * Python-style string case methods
 */
fun String.upper(): String = this.uppercase()
fun String.lower(): String = this.lowercase()

/**
 * Python-style string center
 * "hi".center(6, "*") becomes "**hi**"
 */
fun String.center(width: Int, fillChar: String = " "): String {
    if (width <= this.length) return this
    val totalPadding = width - this.length
    val leftPadding = totalPadding / 2
    val rightPadding = totalPadding - leftPadding
    return fillChar.repeat(leftPadding) + this + fillChar.repeat(rightPadding)
}