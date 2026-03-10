package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TipCalculatorScreen(
    viewModel: TipCalculatorViewModel = viewModel { TipCalculatorViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    DisposableEffect(Unit) {
        println("----------PANTALLA CREADA---------------")
        onDispose {
            println("----------PANTALLA CERRADA---------------")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculadora de Propina",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 24.dp),
            color= Color.Red
        )

        OutlinedTextField(
            value = uiState.billAmount,
            onValueChange = { viewModel.updateBillAmount(it) },
            label = { Text("Total de la Cuenta:") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = uiState.tipPercentage,
            onValueChange = { viewModel.updateTipPercentage(it) },
            label = { Text("Porcentaje de Propina:") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("¿Redondear propina?")
            Switch(
                checked = uiState.roundUp,
                onCheckedChange = { viewModel.updateRoundUp(it) }
            )
        }

        val formattedTip = ((uiState.tipAmount * 100.0).toInt() / 100.0).toString()

        Text(
            text = "TOTAL PROPINA: $$formattedTip",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}