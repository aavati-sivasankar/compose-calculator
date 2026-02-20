package com.sankar.samplees.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sankar.samplees.viewmodel.CalculatorViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.lazy.items


@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {

    var expression by remember { mutableStateOf("") }
    var result = viewModel.result
    val history = viewModel.history
    val isLoading = viewModel.isLoading
    val errorMessage = viewModel.errorMessage


    val buttons = listOf(
        listOf("7", "8", "9", "÷"),
        listOf("4", "5", "6", "×"),
        listOf("1", "2", "3", "-"),
        listOf("0", ".", "⌫", "+"),
        listOf("C","=")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray)
            .padding(16.dp)
    ) {

        // Display Section
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End
        ) {

            Text(
                text = if (expression.isEmpty()) "0" else expression,
                fontSize = 32.sp,
                color = Color.White
            )

            Text(
                text = result,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // History Section

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 8.dp)
        ) {
            items(history.reversed()) { item ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                ) {

                    Text(
                        text = "${item.expression} = ${item.result}",
                        color = Color.White
                    )

                    Text(
                        text = formatTime(item.timeStamp),
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        errorMessage?.let {
            Text(
                text = it,
                color = Color.Red,
                fontSize = 16.sp
            )
        }


        // Buttons Section
        Column {

            buttons.forEach { row ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    row.forEach { label ->

                        Button(
                            onClick = {
                                when (label) {

                                    "C" -> {
                                        expression = ""
                                        result = ""
                                    }
                                    "⌫" -> {
                                        expression = expression.dropLast(1)

                                    }

                                    "=" -> {

                                            viewModel.calculate(expression)

                                    }

                                    else -> {
                                        expression += label
                                    }
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(65.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = when (label) {
                                    "+", "-", "×", "÷", "=" -> Color(0xFFFF9800)
                                    "C","⌫" -> Color.Red
                                    else -> Color.DarkGray
                                }
                            )
                        ) {
                            Text(
                                text = label,
                                fontSize = 22.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}


fun formatTime(timestamp: Long): String {
    val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
    return sdf.format(Date(timestamp))
}


