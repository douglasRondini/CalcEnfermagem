package com.example.calcenfermagem.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcenfermagem.ui.theme.CalcEnfermagemTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToDripRate: () -> Unit,
    onNavigateToDiluicao: () -> Unit = {},
    onNavigateToRediluicao: () -> Unit = {},
    onNavigateToInfusao: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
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
                actions = {
                    IconButton(onClick = onNavigateToHelp) {
                        Icon(
                            imageVector = Icons.Default.HelpOutline,
                            contentDescription = "Ajuda",
                            tint = Color(0xFFD4C0D7)
                        )
                    }
                }
            )
        },
        containerColor = Color(0xFF050406)
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Olá, Profissional",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFE7E0E9)
                )
                Text(
                    text = "Assistente Clínico",
                    fontSize = 12.sp,
                    color = Color(0xFFD4C0D7),
                    letterSpacing = 1.2.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Hero Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF16141C)),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Precisão em cada gota",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFFE7E0E9)
                        )
                        Text(
                            text = "Calcule diluições, rediluições e infusões com segurança.",
                            fontSize = 16.sp,
                            color = Color(0xFFD4C0D7)
                        )
                    }
                }

                // Heartbeat Animation positioned between Hero Card and Grid
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                ) {
                    HeartbeatAnimation()
                }

                // Grid de opções
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item { 
                        OptionCard("Diluição", Icons.Default.Opacity) { onNavigateToDiluicao() } 
                    }
                    item { 
                        OptionCard("Rediluição", Icons.Default.Science) { onNavigateToRediluicao() } 
                    }
                    item { 
                        OptionCard("Dose & Gotejamento", Icons.Default.WaterDrop) { onNavigateToDripRate() } 
                    }
                    item { 
                        OptionCard("Infusão", Icons.Default.Timer) { onNavigateToInfusao() } 
                    }
                    item { 
                        OptionCard("Ajuda", Icons.Default.Help) { onNavigateToHelp() } 
                    }
                }
            }
        }
    }
}

@Composable
fun HeartbeatAnimation() {
    val infiniteTransition = rememberInfiniteTransition(label = "Heartbeat")
    
    val xOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "xOffset"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        val centerY = height / 2f
        
        // Function to calculate Y based on X within a cycle
        fun getHeartbeatY(x: Float, cycleWidth: Float): Float {
            val relativeX = x % cycleWidth
            return when {
                // P wave
                relativeX in (20.dp.toPx()..50.dp.toPx()) -> {
                    val progress = (relativeX - 20.dp.toPx()) / 30.dp.toPx()
                    centerY - (Math.sin(progress * Math.PI).toFloat() * 5.dp.toPx())
                }
                // QRS Complex
                relativeX in (60.dp.toPx()..65.dp.toPx()) -> {
                    val progress = (relativeX - 60.dp.toPx()) / 5.dp.toPx()
                    centerY + (progress * 5.dp.toPx())
                }
                relativeX in (65.dp.toPx()..75.dp.toPx()) -> {
                    val progress = (relativeX - 65.dp.toPx()) / 10.dp.toPx()
                    (centerY + 5.dp.toPx()) - (progress * 50.dp.toPx())
                }
                relativeX in (75.dp.toPx()..85.dp.toPx()) -> {
                    val progress = (relativeX - 75.dp.toPx()) / 10.dp.toPx()
                    (centerY - 45.dp.toPx()) + (progress * 65.dp.toPx())
                }
                relativeX in (85.dp.toPx()..90.dp.toPx()) -> {
                    val progress = (relativeX - 85.dp.toPx()) / 5.dp.toPx()
                    (centerY + 20.dp.toPx()) - (progress * 20.dp.toPx())
                }
                // T wave
                relativeX in (100.dp.toPx()..150.dp.toPx()) -> {
                    val progress = (relativeX - 100.dp.toPx()) / 50.dp.toPx()
                    centerY - (Math.sin(progress * Math.PI).toFloat() * 12.dp.toPx())
                }
                else -> centerY
            }
        }

        val headX = xOffset * width
        val cycleWidth = 250.dp.toPx()
        
        // Draw the tail (history)
        val trailPath = Path()
        val trailLength = 200.dp.toPx()
        val resolution = 2.dp.toPx() // How many pixels between points
        
        var first = true
        var currentX = headX
        while (currentX > headX - trailLength && currentX > 0) {
            val y = getHeartbeatY(currentX, cycleWidth)
            if (first) {
                trailPath.moveTo(currentX, y)
                first = false
            } else {
                trailPath.lineTo(currentX, y)
            }
            currentX -= resolution
        }

        // Draw the trailing line with a fading gradient
        drawPath(
            path = trailPath,
            brush = Brush.horizontalGradient(
                colors = listOf(Color.Transparent, Color.Red.copy(alpha = 0.6f)),
                startX = headX - trailLength,
                endX = headX
            ),
            style = Stroke(width = 2.dp.toPx())
        )

        // Draw the glowing point at the head
        val headY = getHeartbeatY(headX, cycleWidth)
        
        // Outer glow
        drawCircle(
            color = Color.Red.copy(alpha = 0.3f),
            radius = 6.dp.toPx(),
            center = Offset(headX, headY)
        )
        // Inner bright point
        drawCircle(
            color = Color.Red,
            radius = 2.5.dp.toPx(),
            center = Offset(headX, headY)
        )
    }
}

@Composable
fun OptionCard(title: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF16141C)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color(0xFFECB2FF),
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFFE7E0E9)
            )
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun HomeScreenPreview() {
    CalcEnfermagemTheme {
        HomeScreen(onNavigateToDripRate = {})
    }
}
