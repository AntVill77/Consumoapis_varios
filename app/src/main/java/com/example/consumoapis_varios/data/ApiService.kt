package com.example.consumoapis_varios.data

import com.example.consumoapis_varios.model.GamesModel
import com.example.consumoapis_varios.util.Constants.Companion.API_KEY
import com.example.consumoapis_varios.util.Constants.Companion.ENDPOINT
import retrofit2.Response
import retrofit2.http.GET

//remoto
/*
interface ApiService {
    @GET(ENDPOINT + API_KEY)
    suspend fun getGame(): Response<GamesModel>

}
*/

//local
interface  ApiService {
    @GET( "users" )
    suspend  fun  getGame () : GamesModel
}