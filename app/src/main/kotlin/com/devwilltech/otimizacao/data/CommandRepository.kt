package com.devwilltech.otimizacao.data

// ─── Domain model ──────────────────────────────────────────────────────────────
data class AdbCommand(
    val id: Int,
    val category: String,
    val description: String,
    val command: String
)

// ─── Result per command after execution ───────────────────────────────────────
data class CommandResult(
    val command: AdbCommand,
    val success: Boolean,
    val output: String = ""
)

// ─── All 100 optimisation commands + reset + monitors ─────────────────────────
object CommandRepository {

    val resetCommand = AdbCommand(
        id = 0,
        category = "Sistema",
        description = "Restaurar Padrões de Fábrica e Limpar Otimizações",
        command = """
            settings put system peak_refresh_rate 60.0;
            settings put system min_refresh_rate 60.0;
            settings put global window_animation_scale 1.0;
            settings put global transition_animation_scale 1.0;
            settings put global animator_duration_scale 1.0;
            settings put global thermal_limit_refresh_rate 1;
            setprop debug.hwui.renderer "";
            setprop debug.cpurend.vsync true;
            settings put global max_cached_processes 32;
            settings put global low_power 0;
            settings put global app_standby_enabled 1;
            cmd game mode reset com.dts.freefireth;
            cmd game mode reset com.dts.freefiremax;
            cmd appops reset com.dts.freefireth;
            cmd appops reset com.dts.freefiremax;
            cmd deviceidle whitelist -com.dts.freefireth;
            cmd deviceidle whitelist -com.dts.freefiremax;
            settings put global wifi_scan_throttle_enabled 1;
            settings put global wifi_data_performance_mode 0;
            settings put system screen_brightness_mode 1;
            settings put global smart_battery_management_enabled 1;
            settings put global adaptive_battery_management_enabled 1;
            setprop persist.sys.performance.level 0;
            setprop persist.sys.extreme_mode 0;
            am force-stop com.dts.freefireth;
            am force-stop com.dts.freefiremax
        """.trimIndent()
    )

    val monitorCommands = listOf(
        AdbCommand(101, "Monitor", "FPS Brutos - Free Fire Normal",  "dumpsys gfxinfo com.dts.freefireth framestats"),
        AdbCommand(102, "Monitor", "FPS Brutos - Free Fire Max",     "dumpsys gfxinfo com.dts.freefiremax framestats")
    )

    val optimisationCommands: List<AdbCommand> = listOf(
        AdbCommand(1,  "Sistema",    "Status de Otimização",                          "setprop devwilltech.opt.status \"optimized\""),
        AdbCommand(2,  "Sistema",    "Diretório de Cache de Performance",             "mkdir -p /sdcard/Android/data/com.performance.optimizer/cache"),
        AdbCommand(3,  "Tela",       "Taxa Máxima de Hz",                             "settings put system peak_refresh_rate 144.0"),
        AdbCommand(4,  "Tela",       "Taxa Mínima de Hz",                             "settings put system min_refresh_rate 144.0"),
        AdbCommand(5,  "Tela",       "Velocidade das Animações",                      "settings put global window_animation_scale 0.5; settings put global transition_animation_scale 0.5; settings put global animator_duration_scale 0.5"),
        AdbCommand(6,  "Desempenho", "Modo Performance Nativo",                       "cmd power set-mode 0"),
        AdbCommand(7,  "Desempenho", "Mitigação Térmica",                             "settings put global thermal_limit_refresh_rate 0"),
        AdbCommand(8,  "Gráficos",   "Renderização por GPU",                          "setprop debug.hwui.renderer opengl"),
        AdbCommand(9,  "Desempenho", "Ignorar Perfis Restritos",                      "setprop power.those_layers 0"),
        AdbCommand(10, "Jogo",       "Compilar Free Fire – Velocidade Máxima",        "cmd package compile -m speed -f com.dts.freefireth"),
        AdbCommand(11, "Jogo",       "Compilar Free Fire Max – Velocidade Máxima",    "cmd package compile -m speed -f com.dts.freefiremax"),
        AdbCommand(12, "Jogo",       "Forçar Compilação de Layout FF",                "cmd package compile -m speed-profile -f com.dts.freefireth"),
        AdbCommand(13, "Jogo",       "Forçar Compilação de Layout FF Max",            "cmd package compile -m speed-profile -f com.dts.freefiremax"),
        AdbCommand(14, "Sistema",    "Otimizar Cache Dex Geral",                      "cmd package bg-dexopt-job"),
        AdbCommand(15, "Jogo",       "Ignorar Restrições de Fundo – FF",              "cmd appops set com.dts.freefireth RUN_IN_BACKGROUND allow"),
        AdbCommand(16, "Jogo",       "Ignorar Restrições de Fundo – FF Max",          "cmd appops set com.dts.freefiremax RUN_IN_BACKGROUND allow"),
        AdbCommand(17, "Jogo",       "Isentar FF de Economia de Bateria",             "cmd deviceidle whitelist +com.dts.freefireth"),
        AdbCommand(18, "Jogo",       "Isentar FF Max de Economia de Bateria",         "cmd deviceidle whitelist +com.dts.freefiremax"),
        AdbCommand(19, "Jogo",       "Forçar Modo Alta Performance Appops – FF",      "cmd appops set com.dts.freefireth FORCE_DEVICE_IDLE_EXEMPTION allow"),
        AdbCommand(20, "Jogo",       "Forçar Modo Alta Performance Appops – FF Max",  "cmd appops set com.dts.freefiremax FORCE_DEVICE_IDLE_EXEMPTION allow"),
        AdbCommand(21, "Jogo",       "Prioridade Extrema de CPU – FF",                "renice -n -20 \$(pidof com.dts.freefireth) 2>/dev/null"),
        AdbCommand(22, "Jogo",       "Prioridade Extrema de CPU – FF Max",            "renice -n -20 \$(pidof com.dts.freefiremax) 2>/dev/null"),
        AdbCommand(23, "Jogo",       "Prioridade de Agendador de Tarefas – FF",       "chrt -p -f 99 \$(pidof com.dts.freefireth) 2>/dev/null"),
        AdbCommand(24, "Jogo",       "Prioridade de Agendador de Tarefas – FF Max",   "chrt -p -f 99 \$(pidof com.dts.freefiremax) 2>/dev/null"),
        AdbCommand(25, "Gráficos",   "Habilitar Camada Vulkan",                       "setprop debug.hwui.renderer vulkan"),
        AdbCommand(26, "Gráficos",   "Forçar Renderizador Skia GL",                   "setprop debug.hwui.renderer skiagl"),
        AdbCommand(27, "Gráficos",   "Acelerar Composição de Tela HWC",               "setprop debug.sf.hw 1"),
        AdbCommand(28, "Gráficos",   "Desativar Alinhamento VSync",                   "setprop debug.cpurend.vsync false"),
        AdbCommand(29, "Desempenho", "Forçar Thread de GPU Skia",                     "setprop renderthread.skia.reduceopstasksplitting true"),
        AdbCommand(30, "Gráficos",   "Otimizar Cache de Texturas 2D",                 "setprop ro.hwui.texture_cache_size 72"),
        AdbCommand(31, "Gráficos",   "Aumentar Cache de Camadas Gráficas",            "setprop ro.hwui.layer_cache_size 48"),
        AdbCommand(32, "Gráficos",   "Alocação de Renderização de Path",              "setprop ro.hwui.path_cache_size 32"),
        AdbCommand(33, "Gráficos",   "Habilitar Overdraw Debug",                      "setprop debug.hwui.show_overdraw false"),
        AdbCommand(34, "Gráficos",   "Forçar Linhas de Threads de GPU",               "setprop debug.gr.numthreads 4"),
        AdbCommand(35, "Touch",      "Reduzir Latência de Resposta",                  "setprop view.touch_slop 2"),
        AdbCommand(36, "Touch",      "Aumentar Taxa de Amostragem de Toque",          "setprop debug.performance.tuning 1"),
        AdbCommand(37, "Touch",      "Prioridade na Fila de Eventos de Input",        "setprop windowsmgr.max_events_per_sec 300"),
        AdbCommand(38, "Touch",      "Desativar Delay de Toque em Filtros",           "setprop view.scroll_friction 0.005"),
        AdbCommand(39, "Touch",      "Estabilizar Sensibilidade contra Drop de Frame","setprop persist.sys.scrolling.cache 3"),
        AdbCommand(40, "Touch",      "Filtragem Estrita de Input de Toque",           "setprop touch.deviceType touchScreen"),
        AdbCommand(41, "Touch",      "Acelerar Tempo de Resposta do Cursor",          "setprop ro.input.noresample false"),
        AdbCommand(42, "Memória",    "Limpeza de RAM e SystemUI",                     "cmd activity trim-caches; pidof com.android.systemui | xargs kill -9 2>/dev/null"),
        AdbCommand(43, "Memória",    "Desativar Limite de Apps em Segundo Plano",     "settings put global max_cached_processes 64"),
        AdbCommand(44, "Memória",    "Otimização do Alocador de RAM",                 "setprop sys.sysctl.extra_free_kbytes 20480"),
        AdbCommand(45, "Desempenho", "Desativar Verificação de Erros do Dex",         "setprop dalvik.vm.verify-bytecode false"),
        AdbCommand(46, "Desempenho", "Aumentar Tamanho do Buffer de Execução",        "setprop dalvik.vm.heapsize 512m"),
        AdbCommand(47, "Desempenho", "Forçar Alocação Inicial de Memória",            "setprop dalvik.vm.heapstartsize 16m"),
        AdbCommand(48, "Memória",    "Impedir Encerramento Agressivo de Launcher",    "setprop ro.HOME_APP_ADJ -17"),
        AdbCommand(49, "Sistema",    "Limpar Cache de Dalvik VM Completo",            "pm trim-caches 999G"),
        AdbCommand(50, "Memória",    "Forçar Crescimento Limpo de Heap",              "setprop dalvik.vm.heapgrowthlimit 256m"),
        AdbCommand(51, "Memória",    "Ajustar Alocação de Cache JIT",                 "setprop dalvik.vm.jitthreshold 32"),
        AdbCommand(52, "Rede",       "Aumentar Buffer Wi-Fi",                         "setprop net.tcp.buffersize.wifi 262144,524288,1048576,262144,524288,1048576"),
        AdbCommand(53, "Rede",       "Travar Wi-Fi Ativo",                            "settings put global wifi_sleep_policy 2"),
        AdbCommand(54, "Rede",       "Desativar Throttle de Busca Wi-Fi",             "settings put global wifi_scan_throttle_enabled 0"),
        AdbCommand(55, "Rede",       "Forçar Uso Máximo do Chip Wi-Fi",               "settings put global wifi_data_performance_mode 1"),
        AdbCommand(56, "Rede",       "Aumentar Buffer de Rede Móvel LTE/5G",          "setprop net.tcp.buffersize.lte 262144,524288,1048576"),
        AdbCommand(57, "Rede",       "Otimizar Latência de Pacotes TCP",              "setprop net.rmnet0.dns1 8.8.8.8"),
        AdbCommand(58, "Rede",       "Desativar Handover Agressivo de Dados",         "settings put global mobile_data_always_on 1"),
        AdbCommand(59, "Áudio",      "Reduzir Latência de Som em Jogos",              "setprop ro.audio.latency.bg 2"),
        AdbCommand(60, "Áudio",      "Forçar Modo de Baixa Latência Nativo",          "setprop audio.deep_buffer.media false"),
        AdbCommand(61, "Sistema",    "Desativar Captura de Logs Logcat",              "setprop log.tag.all 0"),
        AdbCommand(62, "Sistema",    "Desativar Envio de Relatórios de Erro",         "settings put global send_action_mb_app 0"),
        AdbCommand(63, "Bateria",    "Forçar Desligamento de Economia Ultra",         "settings put secure ultra_powersaving_mode 0"),
        AdbCommand(64, "Bateria",    "Desativar Modo de Baixo Consumo Global",        "settings put global low_power 0"),
        AdbCommand(65, "Bateria",    "Desativar Hibernação de Apps Externa",          "settings put global app_standby_enabled 0"),
        AdbCommand(66, "Sistema",    "Travar Agressor de Desempenho do Kernel",       "setprop ro.config.fha_enable false"),
        AdbCommand(67, "Desempenho", "Habilitar Forçar 4x MSAA",                     "settings put global hardware_accelerated_rendering true"),
        AdbCommand(68, "Desempenho", "Finalizar Otimização Extrema do Sistema",       "setprop devwilltech.opt.engine \"EXTROME_FF_MAX_CLEAN\""),
        AdbCommand(69, "Gráficos",   "Swap Intermitente de Buffers EGL",              "setprop debug.egl.swapinterval 0"),
        AdbCommand(70, "Gráficos",   "Ignorar Profiler de Frames Ocioso",             "setprop debug.egl.hw 1"),
        AdbCommand(71, "Touch",      "Forçar Sincronização de Filtros de Input",      "setprop persist.input.filter.enabled 0"),
        AdbCommand(72, "Touch",      "Remover Limitador de Eventos de Movimento",     "setprop view.touch_slop_precision 1"),
        AdbCommand(73, "Desempenho", "Desativar Controle de Frame Drop por Térmico",  "settings put global thermal_mitigation_ready 0"),
        AdbCommand(74, "Desempenho", "Priorizar Tarefas em Foco no Scheduler",        "setprop sys.use_fifo_ui 1"),
        AdbCommand(75, "Desempenho", "Desativar Verificação de Profiling JIT",        "setprop dalvik.vm.usejitprofiles false"),
        AdbCommand(76, "Memória",    "Alocação Limpa de Buffer Gráfico no Heap",      "setprop ro.config.low_ram false"),
        AdbCommand(77, "Memória",    "Otimizar Garbage Collection para Telas",        "setprop dalvik.vm.gctype \"2g\""),
        AdbCommand(78, "Sistema",    "Desativar Verificação de Logs de Atividades",   "setprop config.disable_atlas true"),
        AdbCommand(79, "Sistema",    "Prevenir Sleep de Thread de Render no Core",    "setprop debug.sf.early_app_phase_offset_ns 5000000"),
        AdbCommand(80, "Sistema",    "Prevenir Sleep de Thread do Hardware Composer", "setprop debug.sf.early_gl_app_phase_offset_ns 15000000"),
        AdbCommand(81, "Bateria",    "Desativar Throttle por Economia Inteligente",   "settings put global smart_battery_management_enabled 0"),
        AdbCommand(82, "Bateria",    "Forçar Desativação de Standby Adaptativo",      "settings put global adaptive_battery_management_enabled 0"),
        AdbCommand(83, "Rede",       "Desativar Suspensão de Dados em Background",    "settings put global bandwidth_avail_polling_ms 0"),
        AdbCommand(84, "Rede",       "Otimizar Janela de Recepção TCP",               "setprop net.tcp.buffersize.default 4096,87380,110208,4096,16384,110208"),
        AdbCommand(85, "Jogo",       "Configurar Modo Alta Performance – FF",         "cmd game mode set --mode 2 com.dts.freefireth"),
        AdbCommand(86, "Jogo",       "Configurar Modo Alta Performance – FF Max",     "cmd game mode set --mode 2 com.dts.freefiremax"),
        AdbCommand(87, "Jogo",       "Desativar Limitadores do Game Dashboard – FF",  "cmd game mode downscale disable com.dts.freefireth"),
        AdbCommand(88, "Jogo",       "Desativar Limitadores do Game Dashboard – Max", "cmd game mode downscale disable com.dts.freefiremax"),
        AdbCommand(89, "Sistema",    "Desativar Coleta de Diagnósticos do Sistema",   "settings put global dropbox_max_files 0"),
        AdbCommand(90, "Desempenho", "Travar Parâmetros de Performance Máxima",       "setprop persist.sys.performance.level 3"),
        AdbCommand(91, "Gráficos",   "Ignorar Atrasos de Buffer no Khronos EGL",      "setprop debug.egl.buffertype 0"),
        AdbCommand(92, "Gráficos",   "Forçar Renderização Direta de Geometria 3D",    "setprop ro.product.gpu.driver 1"),
        AdbCommand(93, "Desempenho", "Aumentar Janela de Execução Concorrente de CPU","setprop persist.sys.cpu.core_ctl 0"),
        AdbCommand(94, "Touch",      "Priorizar Input de Toques Sobre Eventos Virtuais","setprop ro.hardware.input.touchscreen 1"),
        AdbCommand(95, "Sistema",    "Forçar Prioridade I/O em Leitura de APK",       "setprop sys.io.scheduler performance"),
        AdbCommand(96, "Sistema",    "Ignorar Checagem de Assinaturas de Depuração",  "setprop dalvik.vm.dexopt.build.profile false"),
        AdbCommand(97, "Rede",       "Desativar Delay de Reconexão de Socket",        "setprop net.dns.cache_keepalive 1"),
        AdbCommand(98, "Rede",       "Prevenir Estado Idle de Interfaces de Rede",    "settings put global wifi_display_on 1"),
        AdbCommand(99, "Desempenho", "Isolar Processo de Render do Jogo",             "setprop ro.config.hw_quickpower 1"),
        AdbCommand(100,"Sistema",    "Executar Protocolo de Força Bruta Gamer",       "setprop persist.sys.extreme_mode 1")
    )
}
