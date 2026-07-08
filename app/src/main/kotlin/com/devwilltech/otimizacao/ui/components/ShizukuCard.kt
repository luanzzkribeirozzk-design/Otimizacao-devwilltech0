package com.devwilltech.otimizacao.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devwilltech.otimizacao.ShizukuStatus
import com.devwilltech.otimizacao.ui.theme.*

@Composable
fun ShizukuStatusCard(
    status: ShizukuStatus,
    onRequestPermission: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (icon, title, subtitle, color, showButton, buttonText) = when (status) {

        ShizukuStatus.CHECKING -> StatusInfo(
            icon       = "⏳",
            title      = "Verificando Shizuku…",
            subtitle   = "Aguarde um momento",
            color      = TextSecondary,
            showButton = false,
            buttonText = ""
        )

        ShizukuStatus.NOT_INSTALLED -> StatusInfo(
            icon       = "📦",
            title      = "Shizuku não encontrado",
            subtitle   = "Instale o Shizuku pela Play Store ou F-Droid e ative o serviço",
            color      = WarnOrange,
            showButton = false,
            buttonText = ""
        )

        ShizukuStatus.NOT_RUNNING -> StatusInfo(
            icon       = "⚠️",
            title      = "Shizuku não está ativo",
            subtitle   = "Abra o app Shizuku e inicie o serviço via \"Iniciar via ADB\" ou via Root",
            color      = WarnOrange,
            showButton = false,
            buttonText = ""
        )

        ShizukuStatus.PERMISSION_NEEDED -> StatusInfo(
            icon       = "🔐",
            title      = "Permissão necessária",
            subtitle   = "Toque no botão abaixo para autorizar este app no Shizuku",
            color      = NeonYellow,
            showButton = true,
            buttonText = "Autorizar no Shizuku"
        )

        ShizukuStatus.READY -> StatusInfo(
            icon       = "✅",
            title      = "Shizuku Conectado",
            subtitle   = "Todos os comandos estão prontos para executar",
            color      = SuccessGreen,
            showButton = false,
            buttonText = ""
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BackgroundMid)
            .border(
                width = 1.5.dp,
                color = color.copy(alpha = 0.5f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Ícone em bolha
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.12f))
            ) {
                Text(icon, fontSize = 20.sp)
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text       = title,
                    style      = MaterialTheme.typography.titleMedium.copy(
                        color      = color,
                        fontSize   = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text  = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color      = TextSecondary,
                        fontSize   = 12.sp,
                        lineHeight = 17.sp
                    )
                )
            }
        }

        // Botão de autorização — só aparece quando necessário
        AnimatedVisibility(visible = showButton) {
            Column {
                Spacer(Modifier.height(14.dp))
                Button(
                    onClick = onRequestPermission,
                    shape   = RoundedCornerShape(10.dp),
                    colors  = ButtonDefaults.buttonColors(
                        containerColor = NeonYellow,
                        contentColor   = BackgroundDeep
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(buttonText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }

        // Instruções extras para NOT_RUNNING
        AnimatedVisibility(visible = status == ShizukuStatus.NOT_RUNNING) {
            Column {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = DividerColor)
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Como ativar o Shizuku:",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(Modifier.height(6.dp))
                InstructionStep("1", "Instale o Shizuku (Play Store / F-Droid)")
                InstructionStep("2", "Abra o Shizuku → toque em \"Iniciar via ADB\"")
                InstructionStep("3", "Conecte ao PC uma única vez e rode o comando exibido")
                InstructionStep("4", "Pronto! Volte aqui e toque em Autorizar")
                Spacer(Modifier.height(4.dp))
                Text(
                    text  = "Próximas vezes: o Shizuku inicia automaticamente no boot ✓",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color    = SuccessGreen,
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun InstructionStep(number: String, text: String) {
    Row(
        modifier          = Modifier.padding(vertical = 3.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(NeonYellowGlow)
        ) {
            Text(number, color = NeonYellow, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text  = text,
            style = MaterialTheme.typography.bodySmall.copy(
                color    = TextSecondary,
                fontSize = 12.sp
            )
        )
    }
}

// Helper data class para organizar os parâmetros do when()
private data class StatusInfo(
    val icon: String,
    val title: String,
    val subtitle: String,
    val color: androidx.compose.ui.graphics.Color,
    val showButton: Boolean,
    val buttonText: String
)
