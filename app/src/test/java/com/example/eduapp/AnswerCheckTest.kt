package com.example.eduapp

import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class AnswerCheckTest {

    @Test
    fun testCorrectAnswerDetection() {
        val correctAnswer = "10"
        val userAnswer = "10"
        assertTrue(userAnswer == correctAnswer)
    }

    @Test
    fun testWrongAnswerDetection() {
        val correctAnswer = "10"
        val userAnswer = "5"
        assertFalse(userAnswer == correctAnswer)
    }
}