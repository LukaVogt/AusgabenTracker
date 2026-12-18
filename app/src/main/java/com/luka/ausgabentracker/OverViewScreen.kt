package com.luka.ausgabentracker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items

@Composable
fun OverView(
    onNavigateToAddExpenseScreen: () -> Unit,
    expenseList: List<Expense>,
    modifier: Modifier = Modifier

){

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
    ) {

        Spacer(modifier = Modifier.height(80.dp))

        Text(text = "Übersicht", fontSize = 35.sp)

        Spacer(modifier = Modifier.height(40.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(0.9f)

        ) {
            items(expenseList) { expense ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(100.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Row(

                        ) {
                            Text(text = expense.title)

                            Spacer(modifier = Modifier.width(50.dp))

                            Text(text = "${expense.price}€")

                        }

                    }
                }
            }

        }

        Button(
            onClick = {
                onNavigateToAddExpenseScreen()
            }
        ) {
            Text(text = "Fixkosten Hinzufügen")
        }
    }

}