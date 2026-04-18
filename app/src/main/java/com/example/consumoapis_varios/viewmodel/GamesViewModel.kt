package com.example.consumoapis_varios.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
//import com.example.consumoapis_varios.data.apiService
//import com.example.consumoapis_varios.repository.GameRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlin.collections.emptyList
import kotlinx.coroutines.flow.asStateFlow
import com.example.consumoapis_varios.model.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/*@HiltViewModel
class GamesViewModel @Inject constructor(private val gameRepository: GameRepository) : ViewModel() {

    private val _games = MutableStateFlow<List<Result>>(emptyList())

    val games = _games.asStateFlow()

    init {
        fetchGames()
    }

    private fun fetchGames() {

        viewModelScope.launch {
            val result = repository.getMovies(context)
            println("PELÍCULAS: $result") // 👈 prueba clave
            _movies.value = result
        }*/

        /*viewModelScope.launch {
            withContext(Dispatchers.IO) {
            val games = gameRepository.getGames()
            _games.value = games ?: emptyList()
                Log.d("GamesViewModel", "Fetched3 ${gameRepository.getGames()} games")
        }
     }*/
 // }
//}