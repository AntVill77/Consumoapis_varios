package com.example.consumoapis_varios.data

import android.content.Context
import com.example.consumoapis_varios.GamesModelMock
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MockDataSource {
    fun loadMovies(context: Context): List<GamesModelMock> {
        val jsonString = context.assets.open("gamesmock.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<GamesModelMock>>() {}.type
        return Gson().fromJson(jsonString, type)
    }
}