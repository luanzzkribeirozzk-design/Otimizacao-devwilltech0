package com.devwilltech.otimizacao.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devwilltech.otimizacao.MainViewModel
import com.devwilltech.otimizacao.ShizukuStatus
import com.devwilltech.otimizacao.ui.components.*
import com.devwilltech.otimizacao.ui.theme.*

@Composable
fun MainScreen(viewModel: MainViewModel) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Welcome popup
    WelcomePopup(
        visible   = uiState.showWelcomePopup,
        onDismiss = viewModel::dismissWelcomePopup
    )

    val filtered = viewModel.filteredCommands(uiState.selectedCategory)

    LazyColumn(
        modifier            = Modifier
            .fillMaxSize()
            .background(BackgroundDeep),
        contentPadding      = PaddingValues(bottom = 48.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {

        // ── Header @DEVWILLTECH ───────────────────────────────────────────────
        item { WillTechHeader() }

        // ── Card de Status do Shizuku ─────────────────────────────────────────
        item {
            ShizukuStatusCard(
                status              = uiState.shizukuStatus,
                onRequestPermission = viewModel::requestShizukuPermission,
                modifier            = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(14.dp))
        }

        // ── DESATIVAR TUDO — fixo visualmente no topo ─────────────────────────
        item {
            GhostDangerButton(
                text      = "DESATIVAR TUDO",
                onClick   = viewModel::deactivateAll,
                enabled   = uiState.canAct,
                isLoading = uiState.isResetting,
                modifier  = Modifier.padding(horizontal = 16.dp)
            )
        }

        item { Spacer(Modifier.height(10.dp)) }

        // ── ATIVAR TUDO ───────────────────────────────────────────────────────
        item {
            NeonButton(
                text      = "⚡  ATIVAR TUDO  (${uiState.totalCommands} comandos)",
                onClick   = viewModel::activateAll,
                enabled   = uiState.canAct,
                showLock  = uiState.shizukuStatus != ShizukuStatus.READY,
                isLoading = uiState.isRunning,
                modifier  = Modifier.padding(horizontal = 16.dp)
            )
        }

        item { Spacer(Modifier.height(12.dp)) }

        // ── Barra de progresso ────────────────────────────────────────────────
        item {
            AnimatedVisibility(
                visible = uiState.isRunning,
                enter   = fadeIn() + expandVertically(),
                exit    = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    ExecutionProgressBar(
                        current = uiState.currentCommandIndex,
                        total   = uiState.totalCommands
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        }

        // ── Relatório de resultado ────────────────────────────────────────────
        item {
            AnimatedVisibility(
                visible = uiState.showReport,
                enter   = fadeIn() + expandVertically(),
                exit    = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    ReportPanel(
                        results   = uiState.results,
                        onDismiss = viewModel::dismissReport
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        }

        // ── Chips de categoria ────────────────────────────────────────────────
        item {
            LazyRow(
                contentPadding        = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(viewModel.categories) { cat ->
                    CategoryChip(
                        label    = cat,
                        selected = uiState.selectedCategory == cat,
                        onClick  = { viewModel.selectCategory(cat) }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        // ── Título da seção de comandos ───────────────────────────────────────
        item {
            Row(
                modifier              = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    "Comandos · ${filtered.size}",
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp)
                )
                Text(
                    uiState.selectedCategory,
                    style = MaterialTheme.typography.bodySmall.copy(color = NeonYellow)
                )
            }
            Spacer(Modifier.height(8.dp))
        }

        // ── Lista de comandos ─────────────────────────────────────────────────
        items(filtered, key = { it.id }) { cmd ->
            CommandRow(
                command  = cmd,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 3.dp)
            )
        }
    }
}
