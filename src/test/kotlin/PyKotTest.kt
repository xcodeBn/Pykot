package com.xcodebn.pykot

import com.xcodebn.pykot.collections.at
import com.xcodebn.pykot.collections.enumerate
import com.xcodebn.pykot.collections.times
import com.xcodebn.pykot.maps.dict
import com.xcodebn.pykot.maps.get
import com.xcodebn.pykot.numeric.max
import com.xcodebn.pykot.numeric.min
import com.xcodebn.pykot.numeric.pow
import com.xcodebn.pykot.ranges.range
import com.xcodebn.pykot.strings.format
import com.xcodebn.pykot.strings.times
import com.xcodebn.pykot.utils.bool
import com.xcodebn.pykot.utils.float
import com.xcodebn.pykot.utils.int
import com.xcodebn.pykot.utils.len
import com.xcodebn.pykot.utils.str
import com.xcodebn.pykot.utils.type
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PyKotTest {

    @Test
    fun `test string multiplication`() {
        assertEquals("=====", "=" * 5)
        assertEquals("", "hello" * 0)
        assertEquals("abcabc", "abc" * 2)
    }

    @Test
    fun `test string formatting`() {
        assertEquals("Hello World!", "Hello {0}!".format("World"))
        assertEquals("I am 25 years old", "I am {0} years old".format(25))
        assertEquals("a=1, b=2", "{0}={1}, {2}={3}".format("a", 1, "b", 2))
    }

    @Test
    fun `test string membership`() {
        assertTrue("world" in "hello world")
        assertTrue("test" in "testing")
        assertFalse ("xyz" in "hello world")
    }

    @Test
    fun `test list multiplication`() {
        assertEquals(listOf(1, 2, 1, 2, 1, 2), listOf(1, 2) * 3)
        assertEquals(emptyList<Int>(), listOf(1, 2) * 0)
    }

    @Test
    fun `test negative indexing`() {
        val list = listOf("a", "b", "c", "d")
        assertEquals("d", list.at(-1))
        assertEquals("c", list.at(-2))
        assertEquals("a", list.at(0))
        assertEquals("b", list.at(1))
    }

    @Test
    fun `test enumerate`() {
        val result = listOf("a", "b", "c").enumerate()
        assertEquals(listOf(0 to "a", 1 to "b", 2 to "c"), result)
    }

    @Test
    fun `test len function`() {
        assertEquals(5, len("hello"))
        assertEquals(3, len(listOf(1, 2, 3)))
        assertEquals(2, len(mapOf("a" to 1, "b" to 2)))
        assertEquals(3, len(arrayOf(1, 2, 3)))
    }

    @Test
    fun `test type function`() {
        assertEquals("String", type("hello"))
        assertEquals("Integer", type(42))
        assertEquals("ArrayList", type(mutableListOf<Int>()))
        assertEquals("NoneType", type(null))
    }

    @Test
    fun `test range functions`() {
        assertEquals((0..4).toList(), range(5).toList())
        assertEquals((2..7).toList(), range(2, 8).toList())
        assertEquals(listOf(1, 3, 5, 7, 9), range(1, 10, 2))
    }

    @Test
    fun `test power operator`() {
        assertEquals(8, 2 pow 3)
        assertEquals(16, 4 pow 2)
        assertEquals(1, 5 pow 0)
    }

    @Test
    fun `test min max functions`() {
        assertEquals(1, min(3, 1, 4, 1, 5))
        assertEquals(5, max(3, 1, 4, 1, 5))
    }

    @Test
    fun `test dictionary operations`() {
        val myDict = dict("a" to 1, "b" to 2)
        assertEquals(1, myDict.get("a", 0))
        assertEquals(0, myDict.get("c", 0))
        assertTrue("a" in myDict)
        assertFalse("c" in myDict)
    }

    @Test
    fun `test bool function`() {
        assertTrue(bool("hello"))
        assertFalse(bool(""))
        assertTrue(bool(42))
        assertFalse(bool(0))
        assertTrue(bool(listOf(1)))
        assertFalse(bool(emptyList<Int>()))
        assertFalse(bool(null))
    }

    @Test
    fun `test conversion functions`() {
        assertEquals("42", str(42))
        assertEquals("None", str(null))
        assertEquals(42, int("42"))
        assertEquals(1, int(true))
        assertEquals(0, int(false))
        assertEquals(42.5, float("42.5"))
    }
}