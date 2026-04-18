package com.example.consumoapis_varios.data

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

fun  createRetrofit (context: Context) : Retrofit {
    val client = OkHttpClient.Builder()
        .addInterceptor(LocalJsonInterceptor(context))
        .build()

    return Retrofit.Builder()
        .baseUrl( "https://mock.api/" ) // URL falsa, no se usa
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}

//val apiService = createRetrofit(context).create(ApiService:: class .java)