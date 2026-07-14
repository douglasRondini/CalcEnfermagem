package com.example.calcenfermagem.di

import com.example.calcenfermagem.domain.NursingCalculator
import com.example.calcenfermagem.ui.main.MainViewModel
import com.example.calcenfermagem.ui.screens.DilutionViewModel
import com.example.calcenfermagem.ui.screens.DripViewModel
import com.example.calcenfermagem.ui.screens.InfusionViewModel
import com.example.calcenfermagem.ui.screens.RedilutionViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    singleOf(::NursingCalculator)
    viewModel { MainViewModel(get()) }
    viewModel { DilutionViewModel(get()) }
    viewModel { RedilutionViewModel(get()) }
    viewModel { DripViewModel(get()) }
    viewModel { InfusionViewModel(get()) }
}
