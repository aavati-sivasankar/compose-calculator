package com.sankar.samplees.data.repository

import com.sankar.samplees.data.remote.RetrofitInstance

class CalculatorRepository {

    suspend fun calculate(expression: String): String {
        return RetrofitInstance.api.calculate(expression)
    }
}
