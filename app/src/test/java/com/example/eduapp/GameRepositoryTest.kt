package com.example.eduapp

import com.example.eduapp.api.Question
import com.example.eduapp.repository.GameRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock

class GameRepositoryTest {

    private lateinit var repository: GameRepository

    @Mock
    private lateinit var mockDao: com.example.eduapp.database.AppDao

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = GameRepository(mockDao)
    }

    @Test
    fun testFallbackQuestionsNotEmpty() = runBlocking {
        val questions = repository.fetchQuestionsFromInternet()
        assertTrue(questions.isNotEmpty())
        assertEquals(6, questions.size)
    }

    @Test
    fun testEachQuestionHasFourOptions() = runBlocking {
        val questions = repository.fetchQuestionsFromInternet()
        questions.forEach { question ->
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testCorrectAnswerIsInOptions() = runBlocking {
        val questions = repository.fetchQuestionsFromInternet()
        questions.forEach { question ->
            assertTrue(question.options.contains(question.correctAnswer))
        }
    }
}