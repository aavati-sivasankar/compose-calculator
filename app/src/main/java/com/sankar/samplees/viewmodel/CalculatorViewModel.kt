package com.sankar.samplees.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sankar.samplees.data.repository.CalculatorRepository
import kotlinx.coroutines.launch
import com.sankar.samplees.data.model.HistoryItem

class CalculatorViewModel : ViewModel() {

    var history = mutableStateListOf<HistoryItem>()
    private set

    private val repository = CalculatorRepository()

    var result by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun calculate(expression: String) {

        if (expression.matches(Regex("^\\d+(\\.\\d+)?$"))) {
            result = expression
            return
        }
        else
        viewModelScope.launch {
            try {
                isLoading = true
                errorMessage = null

                val fixedExpression = expression
                    .replace("×", "*")
                    .replace("÷", "/")

                result = repository.calculate(fixedExpression)



                history.add(
                    HistoryItem(
                        result = result,
                        expression = expression,
                        timeStamp = System.currentTimeMillis()
                    )
                )

            } catch (e: Exception) {
                errorMessage = "Calculation Failed"
            } finally {
                isLoading = false
            }
        }
    }
}
