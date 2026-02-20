package com.sankar.samplees.data.remote

import com.sankar.samplees.data.model.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface CalculatorApi{
    @GET("v4/")
    suspend fun calculate(
        @Query("expr") expression: String
    ): String

}