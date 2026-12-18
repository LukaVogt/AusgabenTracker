package com.luka.ausgabentracker

import android.icu.util.Currency
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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
    AddExpense
}

@Composable
fun Manager( modifier: Modifier = Modifier) {

    var currentScreen by remember { mutableStateOf(Screen.AddExpense) }

    val expenseList = remember { mutableStateListOf(
        Expense("Miete", 1500)
    ) }

    when(currentScreen){

        Screen.OVERVIEW -> {
            OverView(
                expenseList = expenseList,
                onNavigateToAddExpenseScreen = {currentScreen = Screen.AddExpense}
            )
        }

        Screen.AddExpense -> {
            AddExpense(
                expenseList = expenseList,
                onAddExpense = { expense ->
                    expenseList.add(expense)
                },
                onNavigateToOverViewScreen = { currentScreen = Screen.OVERVIEW}
            )
        }
    }

}

