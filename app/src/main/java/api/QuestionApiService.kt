package com.example.eduapp.api

import retrofit2.http.GET
import retrofit2.http.Query

// This data class represents the entire response from the API
data class TriviaResponse(
    val response_code: Int,      // 0 = success, other numbers = errors
    val results: List<TriviaQuestion>  // List of questions
)

// This data class represents a single question from the API
data class TriviaQuestion(
    val category: String,         // e.g., "Mathematics"
    val type: String,             // "multiple" or "boolean"
    val difficulty: String,       // "easy", "medium", "hard"
    val question: String,         // The actual question text
    val correct_answer: String,   // The correct answer
    val incorrect_answers: List<String>  // List of wrong answers
)

// This is the Question class we'll use in our app
data class Question(
    val options: List<String>,     // All 4 options (1 correct + 3 incorrect, shuffled)
    val correctAnswer: String,     // The correct answer
    val questionText: String       // The question text
)

// This interface defines the API endpoint we'll call
interface QuestionApiService {
    @GET("api.php")   // This is the endpoint path
    suspend fun getQuestions(
        @Query("amount") amount: Int = 6,      // Number of questions (default 6)
        @Query("type") type: String = "multiple"  // Multiple choice questions
    ): TriviaResponse
}