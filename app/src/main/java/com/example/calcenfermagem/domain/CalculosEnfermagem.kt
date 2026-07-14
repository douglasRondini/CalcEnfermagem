package com.example.calcenfermagem.domain

class NursingCalculator {
    
    /**
     * Calcula o volume necessário para uma dose prescrita.
     * V = Dose / Concentração
     */
    fun calculateVolume(dosePrescrita: Double, concentracaoInicial: Double): Double {
        if (concentracaoInicial <= 0) return 0.0
        return dosePrescrita / concentracaoInicial
    }

    /**
     * Calcula a concentração final após diluição.
     * C2 = (C1 * V1) / V2
     */
    fun calculateFinalConcentration(
        concentracaoInicial: Double,
        volumeUtilizado: Double,
        volumeFinal: Double
    ): Double {
        if (volumeFinal <= 0) return 0.0
        return (concentracaoInicial * volumeUtilizado) / volumeFinal
    }

    /**
     * Calcula o gotejamento de soro.
     * @param volume em mL
     * @param timeInMinutes em minutos
     * @param isMicrodrops true para microgotas, false para macrogotas
     */
    fun calculateDripRate(volume: Double, timeInMinutes: Double, isMicrodrops: Boolean): Double {
        if (timeInMinutes <= 0) return 0.0
        val factor = if (isMicrodrops) 60 else 20
        return (volume * factor) / timeInMinutes
    }

    /**
     * Calcula o volume final para atingir uma concentração desejada.
     * V2 = (C1 * V1) / C2
     */
    fun calculateRedilutionVolume(
        concentracaoInicial: Double,
        volumeInicial: Double,
        concentracaoDesejada: Double
    ): Double {
        if (concentracaoDesejada <= 0) return 0.0
        return (concentracaoInicial * volumeInicial) / concentracaoDesejada
    }

    /**
     * Calcula a velocidade de infusão em mL/h.
     */
    fun calculateInfusionRate(volume: Double, timeInHours: Double): Double {
        if (timeInHours <= 0) return 0.0
        return volume / timeInHours
    }
}
