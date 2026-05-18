package com.example.news

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


private const val API_KEY = ""


sealed class NewsUiState {
    object Loading : NewsUiState()
    data class Success(val articles: List<Article>) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NewsRepository(API_KEY)

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    init {
        loadNews()
    }

    private fun loadNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response = repository.getTopHeadlines()
                if (response.status == "ok") {
                    _uiState.value = NewsUiState.Success(response.articles)
                } else {
                    _uiState.value = NewsUiState.Error("API error: ${response.status}")
                }
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }

    fun refreshNews() {
        loadNews()
    }
}