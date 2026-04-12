package com.example.eduapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduapp.api.Question
import com.example.eduapp.database.User
import com.example.eduapp.repository.GameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(
    private val repository: GameRepository
) : ViewModel() {

    // UI State for questions
    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Users from database
    val users = repository.users

    // Sound preference
    var isSoundEnabled by mutableStateOf(true)

    init {
        fetchQuestions()
    }

    fun fetchQuestions() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val fetchedQuestions = repository.fetchQuestionsFromInternet()
                _questions.value = fetchedQuestions
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load questions. Using default questions."
                // Fallback questions are handled in repository
                val fallbackQuestions = repository.fetchQuestionsFromInternet()
                _questions.value = fallbackQuestions
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addGameResult(
        username: String,
        level: String,
        score: Int,
        duration: Int
    ) {
        viewModelScope.launch {
            val user = User(
                username = username,
                level = level,
                score = score,
                duration = duration
            )
            repository.saveGameResult(user)
        }
    }

    fun clearUsers() {
        viewModelScope.launch {
            repository.clearAllResults()
        }
    }
}