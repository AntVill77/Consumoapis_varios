package com.example.consumoapis_varios.repository

import com.example.consumoapis_varios.data.ApiService
import com.example.consumoapis_varios.model.Result
import jakarta.inject.Inject

class GameRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getGames(): List<Result>? {
        val response = apiService.getGame()
        return if (response.isSuccessful) {
            response.body()?.results
        } else {
            null
        }
    }
}