package org.example.project

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.ceil

// ESTADO
data class TipUiState(
    val billAmount: String = "",     // Lo que escribes en la cuenta
    val tipPercentage: String = "",  // Lo que escribes en el porcentaje
    val roundUp: Boolean = false,    // Si el switch está prendido o apagado
    val tipAmount: Double = 0.0      // El resultado final de la propina
)

// VIEWMODEL
class TipCalculatorViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TipUiState())

    val uiState: StateFlow<TipUiState> = _uiState.asStateFlow()

    fun updateBillAmount(amount: String) {
        _uiState.update { it.copy(billAmount = amount) }
        calculateTip() // Cada vez que escribes, se recalcula la propina
    }

    fun updateTipPercentage(percentage: String) {
        _uiState.update { it.copy(tipPercentage = percentage) }
        calculateTip()
    }

    fun updateRoundUp(roundUp: Boolean) {
        _uiState.update { it.copy(roundUp = roundUp) }
        calculateTip()
    }



    // LÓGICA
    private fun calculateTip() {
        val amount = _uiState.value.billAmount.toDoubleOrNull() ?: 0.0
        val tipPercent = _uiState.value.tipPercentage.toDoubleOrNull() ?: 0.0
        var tip = (tipPercent / 100) * amount

        if (_uiState.value.roundUp) {
            tip = ceil(tip)
        }

        _uiState.update { it.copy(tipAmount = tip) }
    }

    override fun onCleared() {
        super.onCleared()
        println("--------------ViewModel DESTRUIDO: onCleared() ejecutado-------------")
    }
}