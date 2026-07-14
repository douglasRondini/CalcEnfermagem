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
fun DripResultScreen(
    onBack: () -> Unit,
    onAjudaClick: () -> Unit,
    viewModel: DripViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    
    DripResultContent(
        uiState = uiState,
        onBack = onBack,
        onAjudaClick = onAjudaClick,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DripResultContent(
    uiState: DripUiState,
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
            DripResultHeroCard(
                result = String.format("%.1f", uiState.result ?: 0.0),
                unit = if (uiState.isMicrodrops) "microgotas/min" else "gotas/min"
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
                        label = "VOLUME",
                        value = uiState.volume,
                        unit = "ml",
                        icon = Icons.Default.WaterDrop,
                        iconTint = Color(0xFFECB2FF)
                    )
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        label = "TEMPO",
                        value = uiState.tempo,
                        unit = "min",
                        icon = Icons.Default.Timer,
                        iconTint = Color(0xFFFFB1C3)
                    )
                }

                FullWidthSummaryCard(
                    label = "EQUIPO UTILIZADO",
                    value = if (uiState.isMicrodrops) "Microgotas" else "Macrogotas",
                    secondaryText = "Fator: ${if (uiState.isMicrodrops) "60" else "20"}",
                    icon = Icons.Default.Settings
                )
            }

            // Safety Note
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF16141C)),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF4B89).copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Nota clínica",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF4B89)
                    )
                    Text(
                        text = "Sempre confirme o equipo utilizado (macro ou microgotas) e valide o cálculo antes da administração.",
                        fontSize = 14.sp,
                        color = Color(0xFFD4C0D7),
                        lineHeight = 20.sp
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
                                text = "Novo Cálculo",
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
fun DripResultHeroCard(result: String, unit: String) {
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
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "VELOCIDADE DE INFUSÃO",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.2.sp,
                color = Color.White.copy(alpha = 0.8f)
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = result,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = unit,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Gotejamento calculado com sucesso.",
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DripResultScreenPreview() {
    CalcEnfermagemTheme {
        DripResultContent(
            uiState = DripUiState(
                volume = "500",
                tempo = "60",
                isMicrodrops = false,
                result = 166.7
            ),
            onBack = {},
            onAjudaClick = {}
        )
    }
}
