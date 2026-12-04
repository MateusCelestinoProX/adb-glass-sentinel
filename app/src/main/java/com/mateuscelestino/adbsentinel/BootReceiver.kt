package com.mateuscelestino.adbsentinel

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action
        Log.i("BootReceiver", "Broadcast recebido: $action. Restaurando Good Lock sem fixar notificação...")

        // Não inicia AdbSentinelService em foreground no boot para evitar ícone fixo sem conexão ativa.
        // O MacAeroHub inicia os recursos sob demanda via ADB (START_RESOURCE).

        // 2. Garante módulos Good Lock habilitados sem abrir telas na cara do usuário
        Thread {
            try {
                Runtime.getRuntime().exec(arrayOf("sh", "-c", "pm enable com.samsung.android.soundassistant 2>/dev/null && pm enable com.samsung.android.sidegesturepad 2>/dev/null"))
            } catch (e: Exception) {
                Log.w("BootReceiver", "Aviso GoodLock boot: ${e.message}")
            }
        }.start()
    }
}
