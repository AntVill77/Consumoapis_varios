package com.example.consumoapis_varios.view

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.consumoapis_varios.viewmodel.GamesViewModelMock

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun GameScreen(viewModel: GamesViewModelMock) {

    val context = LocalContext.current
    val movies by viewModel.movies.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadMovies(context)
    }

    Scaffold(
        modifier = Modifier
            .padding(64.dp)
            .fillMaxSize(),
        topBar = { Text(text = "GAMES")}
    ) {

        LazyColumn(
            modifier = Modifier.padding(it)
        ){
            items(movies.size) { index ->
                GamesItem(movie = movies[index])
            }
        }
    }
}