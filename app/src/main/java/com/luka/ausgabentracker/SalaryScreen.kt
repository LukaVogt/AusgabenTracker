package com.luka.ausgabentracker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Salary(
    onNavigateToOverView: (salary: Int) -> Unit,
    modifier: Modifier = Modifier

){

    var userSalary by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf(0) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()

    ) {

        Spacer(modifier = Modifier.height(100.dp))

        Text(
            text = "Gehaltsangabe",
            fontSize = 35.sp
        )

        Spacer(modifier = Modifier.height(100.dp))

        OutlinedTextField(
            value = userSalary,
            onValueChange = {userSalary = it},
            label = {Text(text = "Netto Monatsgehalt(Ganzzahl)")}
        )

        Spacer(modifier = Modifier.height(100.dp))

        Text(
            text = "Gehalt: $userSalary€",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(100.dp))

        if(userSalary.isNotEmpty()){
            Button(
                onClick = {
                    salary = userSalary.toIntOrNull()?: 0

                    onNavigateToOverView(salary)

                },
                modifier = Modifier
                    .height(50.dp)
                    .width(200.dp)
            ) {
                Text(
                    text = "Bestätigen"
                )
            }
        }

    }

}