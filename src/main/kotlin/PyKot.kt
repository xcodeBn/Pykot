@file:JvmName("PyKot")

package com.xcodebn.pykot



// String extensions
import com.xcodebn.pykot.strings.times
import com.xcodebn.pykot.strings.format
import com.xcodebn.pykot.strings.`in`
import com.xcodebn.pykot.strings.split
import com.xcodebn.pykot.strings.join
import com.xcodebn.pykot.strings.strip
import com.xcodebn.pykot.strings.startswith
import com.xcodebn.pykot.strings.endswith
import com.xcodebn.pykot.strings.upper
import com.xcodebn.pykot.strings.lower
import com.xcodebn.pykot.strings.center

// Collection extensions
import com.xcodebn.pykot.collections.times
import com.xcodebn.pykot.collections.at
import com.xcodebn.pykot.collections.get
import com.xcodebn.pykot.collections.enumerate
import com.xcodebn.pykot.collections.where
import com.xcodebn.pykot.collections.append
import com.xcodebn.pykot.collections.extend
import com.xcodebn.pykot.collections.insert
import com.xcodebn.pykot.collections.pop
import com.xcodebn.pykot.collections.remove
import com.xcodebn.pykot.collections.clear
import com.xcodebn.pykot.collections.list
import com.xcodebn.pykot.collections.sorted
import com.xcodebn.pykot.collections.reversed

// Range extensions
import com.xcodebn.pykot.ranges.range
import com.xcodebn.pykot.ranges.xrange
import com.xcodebn.pykot.ranges.toList

// Map extensions
import com.xcodebn.pykot.maps.get
import com.xcodebn.pykot.maps.keys
import com.xcodebn.pykot.maps.values
import com.xcodebn.pykot.maps.items
import com.xcodebn.pykot.maps.pop
import com.xcodebn.pykot.maps.update
import com.xcodebn.pykot.maps.clear
import com.xcodebn.pykot.maps.dict
import com.xcodebn.pykot.maps.`in`
import com.xcodebn.pykot.maps.setdefault

// Numeric extensions
import com.xcodebn.pykot.numeric.pow
import com.xcodebn.pykot.numeric.abs
import com.xcodebn.pykot.numeric.min
import com.xcodebn.pykot.numeric.max
import com.xcodebn.pykot.numeric.round
import com.xcodebn.pykot.numeric.sum
import com.xcodebn.pykot.numeric.divmod
import com.xcodebn.pykot.numeric.PI
import com.xcodebn.pykot.numeric.E

// Utility functions
import com.xcodebn.pykot.utils.len
import com.xcodebn.pykot.utils.type
import com.xcodebn.pykot.utils.print
import com.xcodebn.pykot.utils.isinstance
import com.xcodebn.pykot.utils.bool
import com.xcodebn.pykot.utils.str
import com.xcodebn.pykot.utils.int
import com.xcodebn.pykot.utils.float
import com.xcodebn.pykot.utils.id
import com.xcodebn.pykot.utils.dir

// Functional extensions
import com.xcodebn.pykot.functional.zip
import com.xcodebn.pykot.functional.map
import com.xcodebn.pykot.functional.filter
import com.xcodebn.pykot.functional.reduce
import com.xcodebn.pykot.functional.any
import com.xcodebn.pykot.functional.all
import com.xcodebn.pykot.functional.next
import com.xcodebn.pykot.functional.iter
import com.xcodebn.pykot.functional.listcomp

/**
 * PyKot - Python-style extensions for Kotlin
 *
 * Usage:
 * ```
 * import com.xcodebn.pykot.*
 *
 * println("=" * 60)
 * val doubled = listOf(1, 2) * 3
 * println(len("hello"))
 * ```
 */
object PyKot {
    const val VERSION = "1.0.0"

    fun info() {
        println("PyKot v$VERSION - Python-style extensions for Kotlin")
        println("https://github.com/xcodebn/pykot")
    }
}