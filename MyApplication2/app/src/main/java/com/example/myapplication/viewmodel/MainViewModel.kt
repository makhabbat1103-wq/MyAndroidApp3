package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.myapplication.model.UiState


class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun calculate(amountStr: String, discountStr: String) {
        val amount = amountStr.toDoubleOrNull()
        val discount = discountStr.toDoubleOrNull()

        when {
            amount == null || discount == null -> {
                _uiState.value = UiState(errorText = "Пожалуйста, введите числа", isValid = false)
            }
            amount < 0 || discount < 0 -> {
                _uiState.value = UiState(errorText = "Значения не могут быть отрицательными", isValid = false)
            }
            discount > 90 -> {
                _uiState.value = UiState(errorText = "Скидка не может быть больше 90%", isValid = false)
            }
            else -> {
                val finalAmount = amount * (1 - discount / 100)
                _uiState.value = UiState(
                    resultText = "Итоговая сумма: %.2f тенге".format(finalAmount),
                    errorText = "",
                    isValid = true
                )
            }
        }
    }
}