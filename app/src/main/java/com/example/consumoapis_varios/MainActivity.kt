package com.example.consumoapis_varios

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.consumoapis_varios.data.MockDataSource
import com.example.consumoapis_varios.repository.GameRepository
import com.example.consumoapis_varios.ui.theme.ConsumoApis_VariosTheme
import com.example.consumoapis_varios.view.GameScreen
//import com.example.consumoapis_varios.view.HomeView
//import com.example.consumoapis_varios.viewmodel.GamesViewModel
import com.example.consumoapis_varios.viewmodel.GamesViewModelMock
import dagger.hilt.android.AndroidEntryPoint

//@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
      //  val viewModel : GamesViewModel by viewModels()
        val repository = GameRepository(MockDataSource())
        val viewModel = GamesViewModelMock(repository)
        enableEdgeToEdge()
        setContent {
            ConsumoApis_VariosTheme {
                GameScreen(viewModel)
               // Log.d("GamesViewModel", "onCreate: ")
              //  HomeView(viewModel)

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConsumoApis_VariosTheme {
        Greeting("Android")
    }
}