package com.example.calcenfermagem.ui.screens

import androidx.lifecycle.ViewModel
import com.example.calcenfermagem.domain.NursingCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DripUiState(
    val volume: String = "",
    val tempo: String = "",
    val peso: String = "",
    val isMicrodrops: Boolean = false,
    val result: Double? = null,
    val error: String? = null
)

class DripViewModel(private val calculator: NursingCalculator) : ViewModel() {
    private val _uiState = MutableStateFlow(DripUiState())
    val uiState: StateFlow<DripUiState> = _uiState.asStateFlow()

    fun onVolumeChange(value: String) {
        _uiState.update { it.copy(volume = value, error = null) }
    }

    fun onTempoChange(value: String) {
        _uiState.update { it.copy(tempo = value, error = null) }
    }

    fun onPesoChange(value: String) {
        _uiState.update { it.copy(peso = value, error = null) }
    }

    fun setEquipoType(isMicrodrops: Boolean) {
        _uiState.update { it.copy(isMicrodrops = isMicrodrops, error = null) }
    }

    fun calculate() {
        val vol = _uiState.value.volume.toDoubleOrNull()
        val t = _uiState.value.tempo.toDoubleOrNull()

        if (vol == null || t == null || t <= 0) {
            _uiState.update { it.copy(error = "Preencha os campos obrigatórios corretamente") }
            return
        }

        val res = calculator.calculateDripRate(vol, t, _uiState.value.isMicrodrops)
        _uiState.update { it.copy(result = res, error = null) }
    }
}
