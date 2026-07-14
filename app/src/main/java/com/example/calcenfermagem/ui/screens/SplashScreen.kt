package com.example.calcenfermagem.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcenfermagem.R
import com.example.calcenfermagem.ui.theme.CalcEnfermagemTheme
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun SplashScreen(
    onContinueClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "Pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulseScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050406))
    ) {
        // Starfield Background
        StarField()

        // Atmospheric Background Glows
        Box(
            modifier = Modifier
                .offset(x = (-50).dp, y = (-50).dp)
                .size(300.dp)
                .blur(40.dp)
                .background(Color(0xFFECB2FF).copy(alpha = 0.25f), CircleShape)
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 50.dp, y = 100.dp)
                .size(400.dp)
                .blur(40.dp)
                .background(Color(0xFFFF4B89).copy(alpha = 0.25f), CircleShape)
        )

        // Large Background Logo
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.Center)
                .size(400.dp)
                .offset(x = 100.dp, y = (-100).dp)
                .blur(60.dp),
            alpha = 0.1f,
            contentScale = ContentScale.Fit
        )

        // Background Decoration Particles (Simplified as a few dots)
        val particleColor1 = Color(0xFFECB2FF)
        val particleColor2 = Color(0xFFFFB1C3)
        
        // Particle implementation (Fixed positions from CSS)
        Particle(69.dp, 673.dp, 5.dp, particleColor1.copy(alpha = 0.27f))
        Particle(290.dp, 802.dp, 3.dp, particleColor2.copy(alpha = 0.18f))
        Particle(306.dp, 52.dp, 2.dp, particleColor1.copy(alpha = 0.53f))
        Particle(78.dp, (-6).dp, 4.dp, particleColor2.copy(alpha = 0.18f))

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Visual Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 32.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .scale(pulseScale)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFFECB2FF))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "App Logo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Calc Enfermagem",
                    color = Color(0xFFECB2FF),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.6).sp
                )
            }

            // Middle Content Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(350.dp)
            ) {
                Text(
                    text = "Boas-vindas ao App de Enfermagem",
                    color = Color(0xFFE7E0E9),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    lineHeight = 32.sp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Cálculos precisos e rápidos para o seu dia a dia na saúde.",
                    color = Color(0xFFD4C0D7),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp,
                    modifier = Modifier.width(280.dp)
                )
            }

            // Bottom Action Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().padding(top = 40.dp)
            ) {
                Button(
                    onClick = onContinueClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(),
                    shape = RoundedCornerShape(12.dp)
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
                        Text(
                            text = "Começar",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Logo Placeholder as background decorative element
                Box(
                    modifier = Modifier
                        .width(200.dp)
                        .height(120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0x16141C).copy(alpha = 0.7f))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .blur(2.dp),
                        alpha = 0.3f
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "DESENVOLVIDO PARA PROFISSIONAIS",
                    color = Color(0xFF9D8BA0).copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.6.sp
                )
            }
        }
    }
}

@Composable
fun StarField() {
    val stars = remember {
        List(50) {
            StarData(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                size = Random.nextFloat() * 2f + 1f,
                alpha = Random.nextFloat() * 0.5f + 0.2f,
                speed = Random.nextFloat() * 0.002f + 0.001f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "StarMovement")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "StarProgress"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        stars.forEach { star ->
            val yPos = ((star.y - (progress * star.speed * 100)) % 1.0f + 1.0f) % 1.0f
            drawCircle(
                color = Color.White.copy(alpha = star.alpha),
                radius = star.size.dp.toPx(),
                center = Offset(star.x * size.width, yPos * size.height)
            )
        }
    }
}

data class StarData(
    val x: Float,
    val y: Float,
    val size: Float,
    val alpha: Float,
    val speed: Float
)

@Composable
fun Particle(x: androidx.compose.ui.unit.Dp, y: androidx.compose.ui.unit.Dp, size: androidx.compose.ui.unit.Dp, color: Color) {
    Box(
        modifier = Modifier
            .offset(x = x, y = y)
            .size(size)
            .background(color, CircleShape)
    )
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun SplashScreenPreview() {
    SplashScreen(onContinueClick = {})
}
