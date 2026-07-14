package com.example.calcenfermagem.ui.screens

import androidx.lifecycle.ViewModel
import com.example.calcenfermagem.domain.NursingCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DilutionUiState(
    val dosePrescrita: String = "",
    val concentracaoInicial: String = "",
    val volumeFinal: String = "",
    val volumeNecessario: Double? = null,
    val concentracaoFinal: Double? = null,
    val error: String? = null
)

class DilutionViewModel(private val calculator: NursingCalculator) : ViewModel() {
    private val _uiState = MutableStateFlow(DilutionUiState())
    val uiState: StateFlow<DilutionUiState> = _uiState.asStateFlow()

    fun onDoseChange(value: String) {
        _uiState.update { it.copy(dosePrescrita = value, error = null) }
    }

    fun onConcentracaoChange(value: String) {
        _uiState.update { it.copy(concentracaoInicial = value, error = null) }
    }

    fun onVolumeFinalChange(value: String) {
        _uiState.update { it.copy(volumeFinal = value, error = null) }
    }

    fun calculate() {
        val dose = _uiState.value.dosePrescrita.toDoubleOrNull()
        val concIni = _uiState.value.concentracaoInicial.toDoubleOrNull()
        val volFin = _uiState.value.volumeFinal.toDoubleOrNull()

        if (dose == null || concIni == null || concIni <= 0) {
            _uiState.update { it.copy(error = "Preencha os campos obrigatórios corretamente") }
            return
        }

        val volNec = calculator.calculateVolume(dose, concIni)
        
        var concFin: Double? = null
        if (volFin != null && volFin > 0) {
            // Se o usuário informou um volume final para diluir a dose aspirada
            // C2 = Dose / V_final
            concFin = dose / volFin
        }

        _uiState.update {
            it.copy(
                volumeNecessario = volNec,
                concentracaoFinal = concFin,
                error = null
            )
        }
    }
}
