package com.example.eduapp

import org.junit.Test
import org.junit.Assert.*

class SimpleTests {

    @Test
    fun testAdditionWorks() {
        val result = 5 + 5
        assertEquals(10, result)
    }

    @Test
    fun testUsernameValidation() {
        fun isValid(name: String): Boolean {
            return name.isNotBlank() && name.length >= 3
        }

        assertTrue(isValid("John"))
        assertFalse(isValid(""))
        assertFalse(isValid("Jo"))
    }

    @Test
    fun testScoreCalculation() {
        var score = 0
        score += 10
        assertEquals(10, score)
        score += 10
        assertEquals(20, score)
    }

    @Test
    fun testTimerFormatting() {
        fun formatTime(seconds: Int): String {
            val minutes = seconds / 60
            val remainingSeconds = seconds % 60
            return String.format("%02d:%02d", minutes, remainingSeconds)
        }

        assertEquals("00:00", formatTime(0))
        assertEquals("00:05", formatTime(5))
        assertEquals("01:00", formatTime(60))
        assertEquals("01:30", formatTime(90))
    }
}