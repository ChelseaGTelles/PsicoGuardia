package com.example.psicoguardia.ui.theme

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import android.telephony.TelephonyManager
import android.util.Log
import android.widget.Toast

class CallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
            
            if (state == TelephonyManager.EXTRA_STATE_RINGING) {
                // El número entrante a veces viene en el extra EXTRA_INCOMING_NUMBER
                val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
                
                val prefs = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                val savedNumber = prefs.getString("numeroPaciente", "")
                val autoMessage = prefs.getString("mensajeAutomatico", "")

                Log.d("CallReceiver", "Llamada entrante: $incomingNumber, Esperado: $savedNumber")

                if (!incomingNumber.isNullOrEmpty() && 
                    !savedNumber.isNullOrEmpty() && 
                    incomingNumber.contains(savedNumber)) { // Usamos contains por si viene con código de país

                    try {
                        val smsManager: SmsManager = context.getSystemService(SmsManager::class.java)
                        
                        if (!autoMessage.isNullOrEmpty()) {
                            smsManager.sendTextMessage(
                                incomingNumber,
                                null,
                                autoMessage,
                                null,
                                null
                            )
                            Toast.makeText(context, "SMS automático enviado a $incomingNumber", Toast.LENGTH_LONG).show()
                        }
                    } catch (e: Exception) {
                        Log.e("CallReceiver", "Error enviando SMS", e)
                    }
                }
            }
        }
    }
}
