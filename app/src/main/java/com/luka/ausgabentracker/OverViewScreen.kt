package com.luka.ausgabentracker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.fontResource
import java.math.MathContext

@Composable
fun OverView(
    newSalary: Int,
    onDeleteExpense: (Expense) -> Unit,
    onNavigateToAddExpenseScreen: () -> Unit,
    expenseList: List<Expense>,
    modifier: Modifier = Modifier

){

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize(0.9f)
    ) {

        Spacer(modifier = Modifier.height(80.dp))

        Text(text = "Übersicht", fontSize = 35.sp)

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Einkommen: $newSalary€",
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(0.7f)

        ) {
            items(expenseList) { expense ->


                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(100.dp)
                ) {

                    var percentage by remember { mutableStateOf((expense.price.toDouble() / newSalary) * 100) }



                    Box(){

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

                                Spacer(modifier = Modifier.width(50.dp))

                                Text(text = "~ ${percentage.toDouble().toBigDecimal(MathContext(3))}%")

                            }


                        }

                        Button(
                            onClick = {
                                onDeleteExpense(expense)

                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                        ) {
                            Text(text = "-", fontSize = 20.sp)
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