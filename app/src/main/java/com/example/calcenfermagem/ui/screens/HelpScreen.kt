package com.example.calcenfermagem.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Ajuda",
                        color = Color(0xFFECB2FF),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF141218)
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF211E25)
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Início") },
                    label = { Text("Início") },
                    selected = false,
                    onClick = { 
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        unselectedIconColor = Color.White.copy(alpha = 0.6f),
                        unselectedTextColor = Color.White.copy(alpha = 0.6f),
                        selectedIconColor = Color(0xFFECB2FF),
                        selectedTextColor = Color(0xFFECB2FF),
                        indicatorColor = Color(0xFFBD00FF).copy(alpha = 0.2f)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Info, contentDescription = "Ajuda") },
                    label = { Text("Ajuda") },
                    selected = true,
                    onClick = { /* já está na ajuda */ },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFECB2FF),
                        selectedTextColor = Color(0xFFECB2FF),
                        indicatorColor = Color(0xFFBD00FF).copy(alpha = 0.2f)
                    )
                )
            }
        },
        containerColor = Color(0xFF050406)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Campo de pesquisa
            var searchQuery by remember { mutableStateOf("") }
            
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Pesquisar guias ou dicas...", color = Color(0xFFD4C0D7)) },
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(color = Color.White),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFECB2FF),
                    unfocusedBorderColor = Color(0xFFD4C0D7),
                    cursorColor = Color(0xFFECB2FF),
                    focusedLabelColor = Color(0xFFECB2FF),
                    unfocusedLabelColor = Color(0xFFD4C0D7)
                )
            )

            // Alerta de segurança clínica
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF16141C).copy(alpha = 0.8f)
                ),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "⚠️ Atenção",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFB4AB)
                    )
                    Text(
                        text = "Sempre confirme a via de administração, compatibilidade do diluente e dosagem antes de iniciar a infusão.",
                        fontSize = 14.sp,
                        color = Color(0xFFD4C0D7)
                    )
                }
            }

            // Guias rápidos
            Text(
                text = "Guias rápidos",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE7E0E9)
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                GuideCard("Cálculo de Gotejamento", "Fórmulas para micro e macrogotas por minuto e hora.")
                GuideCard("Diluição", "Regra de três simples para dosagens precisas.")
                GuideCard("Vasoativos", "Dosagens em mcg/kg/min para bombas de infusão.")
            }

            // Boas práticas hospitalares
            Text(
                text = "Boas práticas hospitalares",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE7E0E9)
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                GuideCard("Segurança do paciente", "Confirme sempre os 5 certos: paciente, medicamento, dose, via e horário.")
                GuideCard("Compatibilidade de soluções", "Verifique interações antes de misturar medicamentos em infusão.")
                GuideCard("Registro clínico", "Documente todos os cálculos e administrações no prontuário.")
            }
        }
    }
}

@Composable
fun GuideCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF16141C)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFECB2FF)
            )
            Text(
                text = description,
                fontSize = 14.sp,
                color = Color(0xFFD4C0D7)
            )
        }
    }
}
