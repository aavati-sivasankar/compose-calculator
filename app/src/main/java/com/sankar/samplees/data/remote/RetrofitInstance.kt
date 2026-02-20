package com.sankar.samplees.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val base_url = "https://api.mathjs.org/"

    val api: CalculatorApi by lazy {
        Retrofit.Builder()
            .baseUrl(base_url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CalculatorApi::class.java)
    }
}