package com.devwilltech.otimizacao.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.devwilltech.otimizacao.ui.theme.*

@Composable
fun WelcomePopup(
    visible: Boolean,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    AnimatedVisibility(
        visible = visible,
        enter   = fadeIn(tween(300)) + scaleIn(tween(300), initialScale = 0.88f),
        exit    = fadeOut(tween(250)) + scaleOut(tween(250), targetScale = 0.88f)
    ) {
        Dialog(
            onDismissRequest = onDismiss,
            properties       = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundModal)
                    .clickable(indication = null, interactionSource = remember {
                        androidx.compose.foundation.interaction.MutableInteractionSource()
                    }) { /* consume tap behind card */ },
                contentAlignment = Alignment.Center
            ) {
                // ── Modal Card ───────────────────────────────────────────────
                Column(
                    modifier = Modifier
                        .padding(horizontal = 28.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(BackgroundMid)
                        .border(
                            width = 1.dp,
                            brush = Brush.verticalGradient(listOf(NeonYellow, BorderNeon)),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // ── Close Button ──────────────────────────────────────────
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(BackgroundSurf)
                                .clickable { onDismiss() },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("✕", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    // ── Avatar Bubble ─────────────────────────────────────────
                    // 🖼️ PLACEHOLDER: Replace the Box below with an AsyncImage or
                    //    Image(painter = painterResource(R.drawable.avatar)) once
                    //    you have the actual avatar asset.
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(listOf(NeonYellowGlow, BackgroundSurf))
                            )
                            .border(2.5.dp, NeonYellow, CircleShape)
                    ) {
                        // Substitute Text emoji with a real Image when ready
                        Text("⚡", fontSize = 40.sp)
                    }

                    Spacer(Modifier.height(16.dp))

                    // ── Welcome Text ──────────────────────────────────────────
                    Text(
                        text      = "Bem-vindo!",
                        style     = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Olá gamer! 👋\n" +
                               "Seu dispositivo está prestes a receber as\n" +
                               "otimizações mais avançadas para Free Fire.\n\n" +
                               "Siga o @DEVWILLTECH nas redes e fique\n" +
                               "por dentro de todas as novidades!",
                        style     = MaterialTheme.typography.bodySmall.copy(
                            lineHeight = 20.sp,
                            color      = TextSecondary
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(4.dp))
                    Text(
                        text      = "— @DEVWILLTECH",
                        style     = MaterialTheme.typography.bodySmall.copy(
                            color      = NeonYellow,
                            fontWeight = FontWeight.SemiBold
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(24.dp))

                    // ── Social Buttons ────────────────────────────────────────
                    Button(
                        onClick = {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://www.tiktok.com/@devwilltech?_r=1&_t=ZS-97XxfTVFer6"))
                            )
                        },
                        shape  = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF010101),
                            contentColor   = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("▶  TikTok — @devwilltech", fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://www.instagram.com/devwilltech"))
                            )
                        },
                        shape  = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE1306C),
                            contentColor   = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("◆  Instagram — @devwilltech", fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(4.dp))
                    TextButton(onClick = onDismiss) {
                        Text("Entrar no App →", color = TextSecondary, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
