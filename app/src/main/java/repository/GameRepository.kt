package com.example.eduapp.repository

import com.example.eduapp.api.Question
import com.example.eduapp.api.RetrofitInstance
import com.example.eduapp.api.TriviaQuestion
import com.example.eduapp.database.AppDao
import com.example.eduapp.database.User
import kotlinx.coroutines.flow.Flow

class GameRepository(
    private val dao: AppDao
) {

    // Get all users from local database
    val users: Flow<List<User>> = dao.getAllUsers()

    // Fetch questions from internet
    suspend fun fetchQuestionsFromInternet(amount: Int = 6): List<Question> {
        return try {
            val response = RetrofitInstance.api.getQuestions(amount)
            if (response.response_code == 0) {
                response.results.map { triviaQuestion ->
                    convertToQuestion(triviaQuestion)
                }
            } else {
                // Return fallback questions if API fails
                getFallbackQuestions()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            getFallbackQuestions()
        }
    }

    private fun convertToQuestion(trivia: TriviaQuestion): Question {
        val allOptions = trivia.incorrect_answers + trivia.correct_answer
        val shuffledOptions = allOptions.shuffled()

        // Decode HTML entities (API returns things like &#039; for apostrophe)
        val decodedQuestion = decodeHtmlEntities(trivia.question)
        val decodedCorrectAnswer = decodeHtmlEntities(trivia.correct_answer)
        val decodedOptions = shuffledOptions.map { decodeHtmlEntities(it) }

        return Question(
            options = decodedOptions,
            correctAnswer = decodedCorrectAnswer,
            questionText = decodedQuestion
        )
    }

    private fun decodeHtmlEntities(text: String): String {
        return text
            .replace("&#039;", "'")
            .replace("&quot;", "\"")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&eacute;", "é")
            .replace("&uuml;", "ü")
    }

    private fun getFallbackQuestions(): List<Question> {
        return listOf(
            Question(listOf("0", "5", "10", "1"), "0", "What is 5 - 5?"),
            Question(listOf("19", "17", "21", "15"), "19", "What is 10 + 9?"),
            Question(listOf("20", "18", "22", "24"), "20", "What is 4 × 5?"),
            Question(listOf("70", "60", "80", "50"), "70", "What is 35 × 2?"),
            Question(listOf("8", "6", "10", "12"), "8", "What is 16 ÷ 2?"),
            Question(listOf("0", "10", "20", "50"), "0", "What is 100 - 100?")
        )
    }

    suspend fun saveGameResult(user: User) {
        dao.insert(user)
    }

    suspend fun clearAllResults() {
        dao.deleteAll()
    }
}