package com.luka.ausgabentracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.luka.ausgabentracker.ui.theme.AusgabenTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AusgabenTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Manager(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

enum class Screen{
    OVERVIEW,
    ADDEXPENSE,
    SALARY,
}

@Composable
fun Manager( modifier: Modifier = Modifier) {

    var currentScreen by remember { mutableStateOf(Screen.SALARY) }
    var newSalary by remember { mutableStateOf(0) }
    var newTotal by remember { mutableStateOf(0) }



    val expenseList = remember { mutableStateListOf(
        Expense("Miete", 1500)
    ) }

    when(currentScreen){

        Screen.OVERVIEW -> {
            OverView(
                newSalary = newSalary,
                expenseList = expenseList,
                onNavigateToAddExpenseScreen = { currentScreen = Screen.ADDEXPENSE},
                onDeleteExpense = {expense ->
                    expenseList.remove(expense)
                }
            )
        }
        Screen.ADDEXPENSE -> {
            AddExpense(
                expenseList = expenseList,
                onAddExpense = { expense ->
                    expenseList.add(expense)
                },
                onNavigateToOverViewScreen = { currentScreen = Screen.OVERVIEW}
            )
        }
        Screen.SALARY -> {
            Salary(
                onNavigateToOverView = {salary ->
                    newSalary = salary

                    currentScreen = Screen.OVERVIEW}
            )
        }
    }

}

