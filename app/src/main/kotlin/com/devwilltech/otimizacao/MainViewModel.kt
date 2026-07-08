package com.devwilltech.otimizacao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devwilltech.otimizacao.data.AdbCommand
import com.devwilltech.otimizacao.data.CommandRepository
import com.devwilltech.otimizacao.data.CommandResult
import com.devwilltech.otimizacao.utils.ShizukuManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// ── Status do Shizuku ──────────────────────────────────────────────────────────
enum class ShizukuStatus {
    CHECKING,           // verificando estado inicial
    NOT_INSTALLED,      // app Shizuku não encontrado
    NOT_RUNNING,        // Shizuku instalado mas serviço inativo
    PERMISSION_NEEDED,  // rodando mas permissão não concedida ainda
    READY               // tudo OK — pode executar comandos
}

// ── UI State ───────────────────────────────────────────────────────────────────
data class MainUiState(
    val showWelcomePopup: Boolean      = true,

    // Shizuku
    val shizukuStatus: ShizukuStatus   = ShizukuStatus.CHECKING,

    // Execução
    val isRunning: Boolean             = false,
    val isResetting: Boolean           = false,
    val currentCommandIndex: Int       = 0,
    val totalCommands: Int             = CommandRepository.optimisationCommands.size,
    val results: List<CommandResult>   = emptyList(),
    val showReport: Boolean            = false,

    // Filtro de categoria
    val selectedCategory: String       = "Todos"
) {
    /** Atalho: os botões de ação ficam habilitados só quando Shizuku está pronto */
    val canAct: Boolean
        get() = shizukuStatus == ShizukuStatus.READY && !isRunning && !isResetting
}

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    // ── Pop-up ─────────────────────────────────────────────────────────────────
    fun dismissWelcomePopup() = _uiState.update { it.copy(showWelcomePopup = false) }

    // ── Shizuku ────────────────────────────────────────────────────────────────

    /** Chamado sempre que o estado do Shizuku pode ter mudado */
    fun refreshShizukuStatus() {
        val status = when {
            !ShizukuManager.isShizukuAvailable()  -> ShizukuStatus.NOT_RUNNING
            !ShizukuManager.isPermissionGranted() -> ShizukuStatus.PERMISSION_NEEDED
            else                                   -> ShizukuStatus.READY
        }
        _uiState.update { it.copy(shizukuStatus = status) }
    }

    /** Solicita permissão ao Shizuku (dispara pop-up nativo do Shizuku) */
    fun requestShizukuPermission() {
        ShizukuManager.requestPermission()
    }

    /** Chamado pela Activity quando o resultado de permissão chega */
    fun onShizukuPermissionResult(granted: Boolean) {
        _uiState.update {
            it.copy(
                shizukuStatus = if (granted) ShizukuStatus.READY
                                else ShizukuStatus.PERMISSION_NEEDED
            )
        }
    }

    // ── Ativar todos os 100 comandos ──────────────────────────────────────────
    fun activateAll() {
        val commands = CommandRepository.optimisationCommands
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isRunning           = true,
                    currentCommandIndex = 0,
                    results             = emptyList(),
                    showReport          = false
                )
            }
            val results = mutableListOf<CommandResult>()
            commands.forEachIndexed { index, cmd ->
                _uiState.update { it.copy(currentCommandIndex = index + 1) }
                val exec = ShizukuManager.execute(cmd.command)
                results.add(
                    CommandResult(
                        command = cmd,
                        success = exec.success,
                        output  = exec.output
                    )
                )
            }
            _uiState.update {
                it.copy(isRunning = false, results = results, showReport = true)
            }
        }
    }

    // ── Desativar / restaurar padrões ─────────────────────────────────────────
    fun deactivateAll() {
        viewModelScope.launch {
            _uiState.update { it.copy(isResetting = true, showReport = false) }
            ShizukuManager.execute(CommandRepository.resetCommand.command)
            _uiState.update { it.copy(isResetting = false, results = emptyList()) }
        }
    }

    fun dismissReport() = _uiState.update { it.copy(showReport = false) }

    // ── Filtro de categoria ───────────────────────────────────────────────────
    fun selectCategory(cat: String) = _uiState.update { it.copy(selectedCategory = cat) }

    val categories: List<String>
        get() = listOf("Todos") +
                CommandRepository.optimisationCommands.map { it.category }.distinct().sorted()

    fun filteredCommands(category: String): List<AdbCommand> =
        if (category == "Todos") CommandRepository.optimisationCommands
        else CommandRepository.optimisationCommands.filter { it.category == category }
}
