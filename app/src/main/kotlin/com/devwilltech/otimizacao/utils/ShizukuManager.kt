package com.devwilltech.otimizacao.utils

import android.content.pm.PackageManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import rikka.shizuku.Shizuku
import rikka.shizuku.ShizukuRemoteProcess

/**
 * ShizukuManager — executa comandos shell privilegiados via Shizuku.
 *
 * Fluxo para o usuário:
 *  1. Instala o app Shizuku (Play Store / F-Droid)
 *  2. Ativa o serviço Shizuku uma única vez (via ADB wireless ou Root)
 *  3. Autoriza este app no pop-up do Shizuku
 *  4. Todos os 100 comandos rodam direto — sem PC, sem root necessário
 */
object ShizukuManager {

    private const val SHIZUKU_PERMISSION_CODE = 1001

    // ── Estado ─────────────────────────────────────────────────────────────────

    /** Retorna true se o serviço Shizuku está rodando e o binder está ativo */
    fun isShizukuAvailable(): Boolean = try {
        Shizuku.pingBinder()
    } catch (e: Exception) {
        false
    }

    /** Retorna true se este app já tem permissão concedida pelo Shizuku */
    fun isPermissionGranted(): Boolean = try {
        when {
            Shizuku.isPreV11() -> true  // v11 anterior não precisa de permissão explícita
            else -> Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
        }
    } catch (e: Exception) {
        false
    }

    /**
     * Dispara o pop-up nativo do Shizuku pedindo autorização ao usuário.
     * O resultado chega no [Shizuku.OnRequestPermissionResultListener] registrado na Activity.
     */
    fun requestPermission() {
        try {
            if (!Shizuku.isPreV11()) {
                Shizuku.requestPermission(SHIZUKU_PERMISSION_CODE)
            }
        } catch (_: Exception) {
            // Shizuku não está ativo — a UI mostrará o status correto
        }
    }

    // ── Registro de listeners (delegados para a Activity) ──────────────────────

    fun addRequestPermissionResultListener(l: Shizuku.OnRequestPermissionResultListener) {
        try { Shizuku.addRequestPermissionResultListener(l) } catch (_: Exception) {}
    }

    fun removeRequestPermissionResultListener(l: Shizuku.OnRequestPermissionResultListener) {
        try { Shizuku.removeRequestPermissionResultListener(l) } catch (_: Exception) {}
    }

    fun addBinderReceivedListener(l: Shizuku.OnBinderReceivedListener) {
        try { Shizuku.addBinderReceivedListener(l) } catch (_: Exception) {}
    }

    fun removeBinderReceivedListener(l: Shizuku.OnBinderReceivedListener) {
        try { Shizuku.removeBinderReceivedListener(l) } catch (_: Exception) {}
    }

    fun addBinderDeadListener(l: Shizuku.OnBinderDeadListener) {
        try { Shizuku.addBinderDeadListener(l) } catch (_: Exception) {}
    }

    fun removeBinderDeadListener(l: Shizuku.OnBinderDeadListener) {
        try { Shizuku.removeBinderDeadListener(l) } catch (_: Exception) {}
    }

    // ── Execução de comandos ───────────────────────────────────────────────────

    /**
     * Executa um comando shell com privilégios de ADB shell (uid 2000) via Shizuku.
     * Equivalente a rodar: `adb shell <command>`
     *
     * @param command  Comando shell completo (ex: "settings put global low_power 0")
     * @return [CommandExecResult] contendo sucesso, saída e código de saída
     */
    suspend fun execute(command: String): CommandExecResult = withContext(Dispatchers.IO) {
        try {
            // Shizuku.newProcess() cria um processo no contexto do shell/ADB
            val process: ShizukuRemoteProcess = Shizuku.newProcess(
                arrayOf("sh", "-c", command),
                null,   // variáveis de ambiente — null = herdar
                null    // diretório de trabalho — null = padrão
            )

            val stdout   = process.inputStream.bufferedReader().readText().trim()
            val stderr   = process.errorStream.bufferedReader().readText().trim()
            val exitCode = process.waitFor()

            CommandExecResult(
                success  = exitCode == 0,
                output   = stdout.ifBlank { if (exitCode == 0) "OK" else stderr },
                exitCode = exitCode
            )

        } catch (e: SecurityException) {
            CommandExecResult(
                success  = false,
                output   = "Permissão negada — autorize o app no Shizuku",
                exitCode = -1
            )
        } catch (e: Exception) {
            CommandExecResult(
                success  = false,
                output   = "Erro: ${e.message ?: "desconhecido"}",
                exitCode = -1
            )
        }
    }
}

/** Resultado de um comando executado via Shizuku */
data class CommandExecResult(
    val success:  Boolean,
    val output:   String,
    val exitCode: Int
)
