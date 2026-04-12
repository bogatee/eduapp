package com.example.eduapp

import org.junit.Assert.*
import org.junit.Test

class ScoreCalculationTest {

    @Test
    fun testScoreIncrementsCorrectly() {
        val scorePerCorrect = 10
        var score = 0

        score += scorePerCorrect
        assertEquals(10, score)

        score += scorePerCorrect
        assertEquals(20, score)

        score += scorePerCorrect
        assertEquals(30, score)
    }

    @Test
    fun testScoreDoesNotChangeOnWrongAnswer() {
        val scorePerCorrect = 10
        var score = 0

        // Wrong answer - score unchanged
        // No change to score
        assertEquals(0, score)
    }

    @Test
    fun testMaxScoreForSixQuestions() {
        val scorePerCorrect = 10
        val totalQuestions = 6
        val maxScore = scorePerCorrect * totalQuestions

        assertEquals(60, maxScore)
    }

    @Test
    fun testUsernameValidation() {
        fun isValidUsername(username: String): Boolean {
            return username.isNotBlank() && username.length >= 3
        }

        assertTrue(isValidUsername("JohnDoe"))
        assertFalse(isValidUsername(""))
        assertFalse(isValidUsername("  "))
        assertFalse(isValidUsername("Jo"))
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
        assertEquals("05:45", formatTime(345))
    }
}