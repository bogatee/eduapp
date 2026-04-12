package com.example.eduapp

import org.junit.Assert.assertEquals
import org.junit.Test

class ScoreCalculationTest {

    @Test
    fun testScoreIncrementsCorrectly() {
        var score = 0
        score += 10
        assertEquals(10, score)
        score += 10
        assertEquals(20, score)
    }

    @Test
    fun testMaxScoreForSixQuestions() {
        val maxScore = 6 * 10
        assertEquals(60, maxScore)
    }

    @Test
    fun testTimerFormatting() {
        fun formatTime(seconds: Int): String {
            val minutes = seconds / 60
            val remainingSeconds = seconds % 60
            return String.format("%02d:%02d", minutes, remainingSeconds)
        }
        assertEquals("01:30", formatTime(90))
    }
}