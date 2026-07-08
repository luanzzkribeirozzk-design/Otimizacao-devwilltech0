package com.devwilltech.otimizacao.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devwilltech.otimizacao.data.AdbCommand
import com.devwilltech.otimizacao.ui.theme.*

// ─── App Header ────────────────────────────────────────────────────────────────
@Composable
fun WillTechHeader(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Subtle neon line accent above handle
        Box(
            modifier = Modifier
                .width(48.dp)
                .height(3.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, NeonYellow, Color.Transparent)
                    ),
                    shape = RoundedCornerShape(2.dp)
                )
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text          = "@DEVWILLTECH",
            style         = MaterialTheme.typography.labelSmall.copy(
                color         = NeonYellow,
                fontWeight    = FontWeight.Bold,
                letterSpacing = 3.sp,
                fontSize      = 11.sp
            )
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text  = "Otimização Will Tech",
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 26.sp),
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text  = "Free Fire · Free Fire MAX",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

// ─── Neon Glow Button ──────────────────────────────────────────────────────────
@Composable
fun NeonButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showLock: Boolean = false,
    isLoading: Boolean = false,
    containerColor: Color = NeonYellow,
    contentColor: Color   = BackgroundDeep
) {
    val alpha     = if (enabled) 1f else 0.35f
    val glowColor = if (enabled) NeonYellowGlow else Color.Transparent

    Box(
        modifier = modifier
            .alpha(alpha)
            .drawBehind {
                // Glow halo effect
                if (enabled) {
                    drawCircle(
                        color  = glowColor,
                        radius = size.minDimension * 0.9f,
                        center = Offset(size.width / 2, size.height / 2)
                    )
                }
            }
    ) {
        Button(
            onClick  = onClick,
            enabled  = enabled && !isLoading,
            shape    = RoundedCornerShape(14.dp),
            colors   = ButtonDefaults.buttonColors(
                containerColor         = containerColor,
                contentColor           = contentColor,
                disabledContainerColor = containerColor.copy(alpha = 0.3f),
                disabledContentColor   = contentColor.copy(alpha = 0.4f)
            ),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier  = Modifier.size(18.dp),
                    color     = contentColor,
                    strokeWidth = 2.dp
                )
                Spacer(Modifier.width(8.dp))
            }
            if (showLock) {
                Text("🔒", fontSize = 14.sp)
                Spacer(Modifier.width(6.dp))
            }
            Text(
                text       = text,
                fontWeight = FontWeight.Bold,
                fontSize   = 15.sp
            )
        }
    }
}

// ─── Ghost / Danger Button (Deactivate) ───────────────────────────────────────
@Composable
fun GhostDangerButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean   = true,
    isLoading: Boolean = false
) {
    OutlinedButton(
        onClick  = onClick,
        enabled  = enabled && !isLoading,
        shape    = RoundedCornerShape(14.dp),
        border   = BorderStroke(1.5.dp, if (enabled) ErrorRed else ErrorRed.copy(alpha = 0.3f)),
        colors   = ButtonDefaults.outlinedButtonColors(
            contentColor         = ErrorRed,
            disabledContentColor = ErrorRed.copy(alpha = 0.35f)
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier  = Modifier.size(18.dp),
                color     = ErrorRed,
                strokeWidth = 2.dp
            )
            Spacer(Modifier.width(8.dp))
        }
        if (enabled && !isLoading) {
            Text("⚠️ ", fontSize = 14.sp)
        }
        Text(text, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

// ─── Connection Status Badge ───────────────────────────────────────────────────
@Composable
fun ConnectionBadge(isConnected: Boolean) {
    Row(
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier              = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isConnected) SuccessGreen.copy(alpha = 0.12f) else ErrorRed.copy(alpha = 0.10f))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(if (isConnected) SuccessGreen else ErrorRed)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text  = if (isConnected) "ADB Conectado" else "ADB Desconectado",
            style = MaterialTheme.typography.bodySmall.copy(
                color      = if (isConnected) SuccessGreen else ErrorRed,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

// ─── Category Chip ─────────────────────────────────────────────────────────────
@Composable
fun CategoryChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val bg     = if (selected) NeonYellow else BackgroundSurf
    val fg     = if (selected) BackgroundDeep else TextSecondary
    val border = if (selected) NeonYellow else BorderNeon

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(
            text      = label,
            color     = fg,
            fontSize  = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

// ─── Command List Row ─────────────────────────────────────────────────────────
@Composable
fun CommandRow(command: AdbCommand, modifier: Modifier = Modifier) {
    Row(
        modifier          = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(BackgroundSurf)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Number badge
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(NeonYellowGlow)
                .border(1.dp, BorderNeon, CircleShape)
        ) {
            Text(
                text      = "${command.id}",
                color     = NeonYellow,
                fontSize  = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text      = command.description,
                style     = MaterialTheme.typography.bodyLarge.copy(fontSize = 13.sp),
                maxLines  = 1,
                overflow  = TextOverflow.Ellipsis
            )
            Text(
                text  = command.category,
                style = MaterialTheme.typography.bodySmall.copy(
                    color    = NeonYellow,
                    fontSize = 10.sp
                )
            )
        }
    }
}

// ─── Progress Bar Strip ────────────────────────────────────────────────────────
@Composable
fun ExecutionProgressBar(current: Int, total: Int, modifier: Modifier = Modifier) {
    val progress = if (total == 0) 0f else current.toFloat() / total.toFloat()

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Aplicando comando $current de $total…",
                style = MaterialTheme.typography.bodySmall.copy(color = NeonYellow)
            )
            Text(
                "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.bodySmall.copy(
                    color      = NeonYellow,
                    fontWeight = FontWeight.Bold
                )
            )
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color          = NeonYellow,
            trackColor     = BackgroundSurf,
            strokeCap      = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

// ─── ADB Input Card ───────────────────────────────────────────────────────────
@Composable
fun AdbInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String   = "",
    modifier: Modifier    = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text  = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color      = TextSecondary,
                fontWeight = FontWeight.Medium
            )
        )
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value         = value,
            onValueChange = onValueChange,
            placeholder   = { Text(placeholder, color = TextDisabled, fontSize = 13.sp) },
            singleLine    = true,
            shape         = RoundedCornerShape(10.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = NeonYellow,
                unfocusedBorderColor = DividerColor,
                focusedTextColor     = TextPrimary,
                unfocusedTextColor   = TextPrimary,
                cursorColor          = NeonYellow,
                focusedContainerColor   = BackgroundSurf,
                unfocusedContainerColor = BackgroundSurf
            ),
            textStyle = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp),
            modifier  = modifier.fillMaxWidth()
        )
    }
}
