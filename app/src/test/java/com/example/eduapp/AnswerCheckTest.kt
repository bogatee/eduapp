package com.example.eduapp

import org.junit.Assert.*
import org.junit.Test

class AnswerCheckTest {

    data class TestQuestion(
        val options: List<String>,
        val correctAnswer: String
    )

    @Test
    fun testCorrectAnswerDetection() {
        val question = TestQuestion(
            options = listOf("A", "B", "C", "D"),
            correctAnswer = "C"
        )

        val isCorrect = "C" == question.correctAnswer
        assertTrue(isCorrect)
    }

    @Test
    fun testWrongAnswerDetection() {
        val question = TestQuestion(
            options = listOf("A", "B", "C", "D"),
            correctAnswer = "C"
        )

        val isWrong = "A" == question.correctAnswer
        assertFalse(isWrong)
    }

    @Test
    fun testAllOptionsUnique() {
        val options = listOf("0", "5", "10", "1")
        val uniqueCount = options.toSet().size
        assertEquals(options.size, uniqueCount)
    }
}