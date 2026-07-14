package com.example.calcenfermagem.ui.screens

import androidx.lifecycle.ViewModel
import com.example.calcenfermagem.domain.NursingCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RedilutionUiState(
    val concentracaoInicial: String = "",
    val volumeInicial: String = "",
    val concentracaoDesejada: String = "",
    val volumeFinal: Double? = null,
    val volumeAdicionar: Double? = null,
    val error: String? = null
)

class RedilutionViewModel(private val calculator: NursingCalculator) : ViewModel() {
    private val _uiState = MutableStateFlow(RedilutionUiState())
    val uiState: StateFlow<RedilutionUiState> = _uiState.asStateFlow()

    fun onConcentracaoInicialChange(value: String) {
        _uiState.update { it.copy(concentracaoInicial = value, error = null) }
    }

    fun onVolumeInicialChange(value: String) {
        _uiState.update { it.copy(volumeInicial = value, error = null) }
    }

    fun onConcentracaoDesejadaChange(value: String) {
        _uiState.update { it.copy(concentracaoDesejada = value, error = null) }
    }

    fun calculate() {
        val c1 = _uiState.value.concentracaoInicial.toDoubleOrNull()
        val v1 = _uiState.value.volumeInicial.toDoubleOrNull()
        val c2 = _uiState.value.concentracaoDesejada.toDoubleOrNull()

        if (c1 == null || v1 == null || c2 == null || c2 <= 0) {
            _uiState.update { it.copy(error = "Preencha os campos obrigatórios corretamente") }
            return
        }

        val v2 = calculator.calculateRedilutionVolume(c1, v1, c2)
        val vAdd = v2 - v1

        if (vAdd < 0) {
            _uiState.update { it.copy(error = "A concentração desejada deve ser menor que a inicial para rediluição") }
            return
        }

        _uiState.update {
            it.copy(
                volumeFinal = v2,
                volumeAdicionar = vAdd,
                error = null
            )
        }
    }
}
