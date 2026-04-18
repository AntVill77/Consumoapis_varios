package com.example.consumoapis_varios.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumoapis_varios.GamesModelMock
import com.example.consumoapis_varios.repository.GameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GamesViewModelMock(
    private val repository: GameRepository
) : ViewModel() {

    private val _movies = MutableStateFlow<List<GamesModelMock>>(emptyList())
    val movies: StateFlow<List<GamesModelMock>> = _movies

    fun loadMovies(context: Context) {
        viewModelScope.launch {
            _movies.value = repository.getMovies(context)
        }
    }
}