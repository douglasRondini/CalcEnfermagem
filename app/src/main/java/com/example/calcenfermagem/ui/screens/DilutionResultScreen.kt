package com.example.calcenfermagem.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcenfermagem.ui.components.FullWidthSummaryCard
import com.example.calcenfermagem.ui.components.SummaryCard
import com.example.calcenfermagem.ui.theme.CalcEnfermagemTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun DilutionResultScreen(
    onBack: () -> Unit,
    onAjudaClick: () -> Unit,
    viewModel: DilutionViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    
    DilutionResultContent(
        uiState = uiState,
        onBack = onBack,
        onAjudaClick = onAjudaClick,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DilutionResultContent(
    uiState: DilutionUiState,
    onBack: () -> Unit,
    onAjudaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Calc Enfermagem",
                        color = Color(0xFFECB2FF),
                        fontSize = 24.sp,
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
                            tint = Color(0xFFECB2FF)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAjudaClick) {
                        Icon(Icons.Default.Help, contentDescription = null, tint = Color(0xFFD4C0D7))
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
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Result Visualization Area (Hero Card)
            ResultHeroCard(
                value = String.format("%.2f", uiState.volumeNecessario ?: 0.0),
                unit = "ml"
            )

            // Input Summary Table (Bento Style)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        label = "DOSE PRESCRITA",
                        value = uiState.dosePrescrita,
                        unit = "mg",
                        icon = Icons.Default.Medication,
                        iconTint = Color(0xFFECB2FF)
                    )
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        label = "CONCENTRAÇÃO",
                        value = uiState.concentracaoInicial,
                        unit = "mg/ml",
                        icon = Icons.Default.Science,
                        iconTint = Color(0xFFFFB1C3)
                    )
                }

                uiState.volumeFinal.takeIf { it.isNotEmpty() }?.let { volFinal ->
                    FullWidthSummaryCard(
                        label = "VOLUME FINAL DILUÍDO",
                        value = "$volFinal ml",
                        secondaryText = "Concentração final: ${String.format("%.2f", uiState.concentracaoFinal ?: 0.0)} mg/ml",
                        icon = Icons.Default.Opacity
                    )
                }
            }

            // Action Buttons
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = onBack,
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
                            Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Nova Diluição",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                Button(
                    onClick = { /* Share logic */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2B292F))
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = Color(0xFFE7E0E9))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Compartilhar",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFFE7E0E9)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ResultHeroCard(value: String, unit: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(261.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFFBD00FF), Color(0xFFFF4B89))
                )
            )
            .padding(24.dp)
    ) {
        // Decorative background blur element
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 40.dp, y = (-40).dp)
                .size(160.dp)
                .blur(32.dp)
                .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(9999.dp))
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "VOLUME A ASPIRAR",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.2.sp,
                color = Color.White.copy(alpha = 0.8f)
            )

            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = value,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.96).sp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = unit,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(84.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black.copy(alpha = 0.2f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Verifique sempre os 5 certos antes da administração da dose.",
                        fontSize = 15.sp,
                        color = Color.White,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DilutionResultScreenPreview() {
    CalcEnfermagemTheme {
        DilutionResultContent(
            uiState = DilutionUiState(
                dosePrescrita = "250",
                concentracaoInicial = "50",
                volumeNecessario = 5.0,
                volumeFinal = "100",
                concentracaoFinal = 2.5
            ),
            onBack = {},
            onAjudaClick = {}
        )
    }
}
