package com.example.consumoapis_varios.view

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
//import com.example.consumoapis_varios.viewmodel.GamesViewModel

/*@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeView(viewModel: GamesViewModel){
    val games by viewModel.games.collectAsState()
    Scaffold(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        topBar = { Text(text = "GAMES")}
    ){ paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            items(games){item ->
                Card(
                    shape = RoundedCornerShape(5.dp),
                    modifier = Modifier.padding(10.dp)
                        .shadow(40.dp)
                ){
                    Column (){
                        AsyncImage(
                            model = item.background_image,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                        )
                    }
                }
                Text(text = item.name)
            }
        }
    }

}*/
