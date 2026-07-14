package com.example.calcenfermagem.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Opacity
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcenfermagem.ui.theme.CalcEnfermagemTheme
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DilutionScreen(
    onBack: () -> Unit,
    onNavigateToResult: () -> Unit,
    viewModel: DilutionViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Calc Enfermagem",
                        color = Color(0xFFECB2FF),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF141218)
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        containerColor = Color(0xFF050406)
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            Column {
                Text(
                    text = "Cálculo de Diluição",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Calcule a concentração final e o volume necessário para administração.",
                    fontSize = 14.sp,
                    color = Color(0xFFD4C0D7)
                )
            }

            // Input: Dose Prescrita
            CalculationInputCard(
                value = uiState.dosePrescrita,
                onValueChange = { viewModel.onDoseChange(it) },
                label = "DOSE PRESCRITA",
                unit = "mg",
                icon = Icons.Default.Medication
            )

            // Input: Concentração Disponível
            CalculationInputCard(
                value = uiState.concentracaoInicial,
                onValueChange = { viewModel.onConcentracaoChange(it) },
                label = "CONCENTRAÇÃO DISPONÍVEL",
                unit = "mg/ml",
                icon = Icons.Default.Science
            )

            // Input: Volume Final (Opcional)
            CalculationInputCard(
                value = uiState.volumeFinal,
                onValueChange = { viewModel.onVolumeFinalChange(it) },
                label = "VOLUME FINAL (OPCIONAL)",
                unit = "ml",
                icon = Icons.Default.Opacity
            )

            // Button
            Button(
                onClick = { 
                    viewModel.calculate()
                    if (viewModel.uiState.value.error == null && viewModel.uiState.value.volumeNecessario != null) {
                        onNavigateToResult()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                contentPadding = PaddingValues(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFFBD00FF), Color(0xFFFF4B89))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Calcular",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.Calculate,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Results Card
            if (uiState.volumeNecessario != null || uiState.error != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF16141C)),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF252329))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (uiState.error != null) {
                            Text(
                                text = uiState.error!!,
                                color = Color.Red.copy(alpha = 0.8f),
                                fontSize = 14.sp
                            )
                        } else {
                            Text(
                                text = "Resultado:",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE7E0E9)
                            )
                            
                            ResultRow(
                                label = "Volume a aspirar:",
                                value = "${String.format("%.2f", uiState.volumeNecessario)} ml"
                            )

                            uiState.concentracaoFinal?.let {
                                ResultRow(
                                    label = "Concentração final:",
                                    value = "${String.format("%.2f", it)} mg/ml"
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "⚠️ Verifique sempre os 5 certos antes da administração.",
                                fontSize = 11.sp,
                                color = Color(0xFFD4C0D7),
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color(0xFFD4C0D7), fontSize = 16.sp)
        Text(text = value, color = Color(0xFFECB2FF), fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CalculationInputCard(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    unit: String,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF16141C)),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF252329))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFFECB2FF),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = label,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD4C0D7),
                    letterSpacing = 0.5.sp
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                    cursorBrush = Brush.verticalGradient(listOf(Color(0xFFECB2FF), Color(0xFFECB2FF))),
                    decorationBox = { innerTextField ->
                        if (value.isEmpty()) {
                            Text(
                                text = "0.0",
                                color = Color(0xFF48464C),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        innerTextField()
                    }
                )
                Text(
                    text = unit,
                    color = Color(0xFFD4C0D7),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DilutionScreenPreview() {
    CalcEnfermagemTheme {
        DilutionScreen(onBack = {}, onNavigateToResult = {})
    }
}
