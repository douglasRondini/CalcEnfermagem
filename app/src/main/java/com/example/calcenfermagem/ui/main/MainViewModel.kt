package com.example.calcenfermagem.ui.main

import androidx.lifecycle.ViewModel
import com.example.calcenfermagem.domain.NursingCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel(private val calculator: NursingCalculator) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun calculateDripRate(volume: Double, timeInHours: Double, isMicrodrops: Boolean = false) {
        if (timeInHours > 0) {
            val timeInMinutes = timeInHours * 60
            val dropsPerMinute = calculator.calculateDripRate(volume, timeInMinutes, isMicrodrops)
            val unit = if (isMicrodrops) "microgotas/min" else "gotas/min"
            _uiState.value = _uiState.value.copy(
                result = "Gotejamento: ${String.format("%.2f", dropsPerMinute)} $unit"
            )
        } else {
            _uiState.value = _uiState.value.copy(result = "Tempo deve ser maior que zero")
        }
    }
}

data class MainUiState(
    val result: String = ""
)
