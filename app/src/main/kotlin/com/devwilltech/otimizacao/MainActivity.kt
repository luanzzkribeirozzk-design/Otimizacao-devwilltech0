package com.devwilltech.otimizacao

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.devwilltech.otimizacao.ui.screens.MainScreen
import com.devwilltech.otimizacao.ui.theme.OtimizacaoWillTechTheme
import com.devwilltech.otimizacao.utils.ShizukuManager
import rikka.shizuku.Shizuku

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    // ── Shizuku listeners ──────────────────────────────────────────────────────

    /** Chamado quando o resultado do pedido de permissão ao Shizuku chega */
    private val permissionListener = Shizuku.OnRequestPermissionResultListener { _, grantResult ->
        val granted = grantResult == android.content.pm.PackageManager.PERMISSION_GRANTED
        viewModel.onShizukuPermissionResult(granted)
    }

    /** Chamado quando o binder do Shizuku fica disponível (serviço iniciado) */
    private val binderReceivedListener = Shizuku.OnBinderReceivedListener {
        viewModel.refreshShizukuStatus()
    }

    /** Chamado quando o binder do Shizuku morre (serviço parado) */
    private val binderDeadListener = Shizuku.OnBinderDeadListener {
        viewModel.refreshShizukuStatus()
    }

    // ── Lifecycle ──────────────────────────────────────────────────────────────

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Registra listeners do Shizuku
        ShizukuManager.addRequestPermissionResultListener(permissionListener)
        ShizukuManager.addBinderReceivedListener(binderReceivedListener)
        ShizukuManager.addBinderDeadListener(binderDeadListener)

        setContent {
            OtimizacaoWillTechTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Atualiza status sempre que o usuário volta ao app
        // (ex: voltou depois de ativar o Shizuku nas configurações)
        viewModel.refreshShizukuStatus()
    }

    override fun onDestroy() {
        super.onDestroy()
        ShizukuManager.removeRequestPermissionResultListener(permissionListener)
        ShizukuManager.removeBinderReceivedListener(binderReceivedListener)
        ShizukuManager.removeBinderDeadListener(binderDeadListener)
    }
}
