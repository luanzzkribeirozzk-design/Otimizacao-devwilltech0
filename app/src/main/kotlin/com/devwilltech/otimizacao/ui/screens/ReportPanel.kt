package com.devwilltech.otimizacao.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.devwilltech.otimizacao.data.CommandResult
import com.devwilltech.otimizacao.ui.theme.*

@Composable
fun ReportPanel(
    results:   List<CommandResult>,
    onDismiss: () -> Unit,
    modifier:  Modifier = Modifier
) {
    val successes = results.count { it.success }
    val failures  = results.count { !it.success }

    Column(modifier = modifier.fillMaxWidth()) {
        // ── Summary Banner ────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(BackgroundMid)
                .border(1.dp, NeonYellow.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text      = "✅  Otimização Concluída!",
                    style     = MaterialTheme.typography.titleMedium.copy(
                        color      = SuccessGreen,
                        fontSize   = 16.sp
                    )
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text  = "$successes comandos aplicados com sucesso",
                    style = MaterialTheme.typography.bodySmall.copy(color = SuccessGreen)
                )
                if (failures > 0) {
                    Text(
                        text  = "$failures falha${if (failures > 1) "s" else ""} (permissão ou não suportado)",
                        style = MaterialTheme.typography.bodySmall.copy(color = WarnOrange)
                    )
                }
            }
            // Ring chart placeholder
            Box(
                contentAlignment = Alignment.Center,
                modifier         = Modifier.size(56.dp)
            ) {
                CircularProgressIndicator(
                    progress  = { successes.toFloat() / results.size.toFloat() },
                    modifier  = Modifier.size(56.dp),
                    color     = SuccessGreen,
                    trackColor = ErrorRed.copy(alpha = 0.25f),
                    strokeWidth = 5.dp
                )
                Text(
                    text      = "${(successes * 100 / results.size)}%",
                    fontSize  = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color     = TextPrimary,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // ── Detail list (failures only — keep it brief) ───────────────────────
        if (failures > 0) {
            Text(
                "Comandos com falha:",
                style    = MaterialTheme.typography.bodySmall.copy(color = WarnOrange),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            LazyColumn(
                modifier      = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(BackgroundSurf),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(results.filter { !it.success }) { result ->
                    Row(
                        modifier          = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(ErrorRed.copy(alpha = 0.07f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("✗ ", color = ErrorRed, fontSize = 11.sp)
                        Column {
                            Text(
                                text  = "[${result.command.id}] ${result.command.description}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color    = TextPrimary,
                                    fontSize = 11.sp
                                )
                            )
                            Text(
                                text  = result.output,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color    = TextSecondary,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        OutlinedButton(
            onClick  = onDismiss,
            shape    = RoundedCornerShape(10.dp),
            border   = androidx.compose.foundation.BorderStroke(1.dp, DividerColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Fechar Relatório", color = TextSecondary)
        }
    }
}
