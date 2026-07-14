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
fun RedilutionResultScreen(
    onBack: () -> Unit,
    onAjudaClick: () -> Unit,
    viewModel: RedilutionViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    
    RedilutionResultContent(
        uiState = uiState,
        onBack = onBack,
        onAjudaClick = onAjudaClick,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RedilutionResultContent(
    uiState: RedilutionUiState,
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
            RedilutionResultHeroCard(
                finalVolume = String.format("%.2f", uiState.volumeFinal ?: 0.0),
                volumeToAdd = String.format("%.2f", uiState.volumeAdicionar ?: 0.0)
            )

            // Input Summary
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "RESUMO DO CÁLCULO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD4C0D7),
                    letterSpacing = 1.sp
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        label = "CONC. INICIAL",
                        value = uiState.concentracaoInicial,
                        unit = "mg/ml",
                        icon = Icons.Default.Science,
                        iconTint = Color(0xFFECB2FF)
                    )
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        label = "VOLUME INICIAL",
                        value = uiState.volumeInicial,
                        unit = "ml",
                        icon = Icons.Default.Opacity,
                        iconTint = Color(0xFFFFB1C3)
                    )
                }

                FullWidthSummaryCard(
                    label = "CONCENTRAÇÃO DESEJADA",
                    value = "${uiState.concentracaoDesejada} mg/ml",
                    secondaryText = "Rediluição final",
                    icon = Icons.Default.WaterDrop
                )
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
                                text = "Nova Rediluição",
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
fun RedilutionResultHeroCard(finalVolume: String, volumeToAdd: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFFBD00FF), Color(0xFFFF4B89))
                )
            )
            .padding(24.dp)
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 40.dp, y = (-40).dp)
                .size(160.dp)
                .blur(32.dp)
                .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(9999.dp))
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "SOLVENTE A ADICIONAR",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.2.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = volumeToAdd,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ml",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "VOLUME FINAL TOTAL",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "$finalVolume ml",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black.copy(alpha = 0.2f))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Verifique os 5 certos antes da administração.",
                        fontSize = 13.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RedilutionResultScreenPreview() {
    CalcEnfermagemTheme {
        RedilutionResultContent(
            uiState = RedilutionUiState(
                concentracaoInicial = "500",
                volumeInicial = "10",
                concentracaoDesejada = "100",
                volumeFinal = 50.0,
                volumeAdicionar = 40.0
            ),
            onBack = {},
            onAjudaClick = {}
        )
    }
}
