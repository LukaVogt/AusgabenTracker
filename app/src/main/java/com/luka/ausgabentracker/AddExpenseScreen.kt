package com.luka.ausgabentracker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddExpense(
    expenseList: List<Expense>,
    onAddExpense: (Expense) -> Unit,
    onNavigateToOverViewScreen: () -> Unit,
    modifier: Modifier = Modifier
){
    var expenseTitle by remember { mutableStateOf("") }
    var expensePrice by remember { mutableStateOf("") }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
    ) {

        Spacer(modifier = Modifier.height(100.dp))

        OutlinedTextField(
            value = expenseTitle,
            onValueChange = {expenseTitle = it},
            label = {Text(text = "Fixkost name ")}
        )

        Spacer(modifier = Modifier.height(100.dp))

        OutlinedTextField(
            value = expensePrice,
            onValueChange = {expensePrice = it},
            label = {Text(text = "Kosten (in €)")}
        )


        Spacer(modifier = Modifier.height(100.dp))

        if (expenseTitle.isNotEmpty() && expensePrice.isNotEmpty()){

            Button(
                onClick = {

                    val expensePriceFormat = expensePrice.toIntOrNull() ?: 0
                    onAddExpense(Expense(expenseTitle, expensePriceFormat))
                    onNavigateToOverViewScreen()
                }
            ) {
                Text(text = "Hinzufügen")
            }

        }
    }

}
