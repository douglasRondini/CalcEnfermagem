package com.example.calcenfermagem.ui.screens

import androidx.lifecycle.ViewModel
import com.example.calcenfermagem.domain.NursingCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class InfusionUiState(
    val volumeTotal: String = "",
    val tempoInfusao: String = "",
    val mlPerHour: Double? = null,
    val dropsPerMinute: Double? = null,
    val microDropsPerMinute: Double? = null,
    val error: String? = null
)

class InfusionViewModel(private val calculator: NursingCalculator) : ViewModel() {
    private val _uiState = MutableStateFlow(InfusionUiState())
    val uiState: StateFlow<InfusionUiState> = _uiState.asStateFlow()

    fun onVolumeChange(value: String) {
        _uiState.update { it.copy(volumeTotal = value, error = null) }
    }

    fun onTempoChange(value: String) {
        _uiState.update { it.copy(tempoInfusao = value, error = null) }
    }

    fun calculate() {
        val vol = _uiState.value.volumeTotal.toDoubleOrNull()
        val tempo = _uiState.value.tempoInfusao.toDoubleOrNull()

        if (vol == null || tempo == null || tempo <= 0) {
            _uiState.update { it.copy(error = "Preencha os campos obrigatórios corretamente") }
            return
        }

        val mlh = calculator.calculateInfusionRate(vol, tempo)
        // Macrogotas = Vol / (3 * Tempo)
        val drops = vol / (3 * tempo)
        // Microgotas = Vol / Tempo (igual a ml/h)
        val microDrops = mlh

        _uiState.update {
            it.copy(
                mlPerHour = mlh,
                dropsPerMinute = drops,
                microDropsPerMinute = microDrops,
                error = null
            )
        }
    }
}
