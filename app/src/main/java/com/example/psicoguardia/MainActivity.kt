package com.example.psicoguardia

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import com.example.psicoguardia.ui.theme.PantallaPrincipal
import com.example.psicoguardia.ui.theme.PsicoGuardiaTheme

class MainActivity : ComponentActivity() {

    private val permisosRequeridos = arrayOf(
        Manifest.permission.READ_PHONE_STATE,
        Manifest.permission.READ_CALL_LOG,
        Manifest.permission.SEND_SMS
    )

    private val permisosLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result ->
            val todosConcedidos = result.values.all { it }
            if (!todosConcedidos) {
                mostrarDialogoPermisos = true
            }
        }

    private var mostrarDialogoPermisos by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        verificarYSolicitarPermisos()

        setContent {
            PsicoGuardiaTheme {
                if (mostrarDialogoPermisos) {
                    AlertDialog(
                        onDismissRequest = { mostrarDialogoPermisos = false },
                        title = { Text("Permisos necesarios") },
                        text = { Text("Esta aplicación necesita permisos de Teléfono, Registro de llamadas y SMS para funcionar correctamente. Por favor, acéptalos en la configuración.") },
                        confirmButton = {
                            Button(onClick = {
                                mostrarDialogoPermisos = false
                                abrirConfiguracionApp()
                            }) {
                                Text("Ir a Configuración")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { mostrarDialogoPermisos = false }) {
                                Text("Cancelar")
                            }
                        }
                    )
                }
                PantallaPrincipal(this)
            }
        }
    }

    private fun verificarYSolicitarPermisos() {
        val faltanPermisos = permisosRequeridos.any {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }

        if (faltanPermisos) {
            permisosLauncher.launch(permisosRequeridos)
        }
    }

    private fun abrirConfiguracionApp() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
        }
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        val faltanPermisos = permisosRequeridos.any {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        if (!faltanPermisos) {
            mostrarDialogoPermisos = false
        }
    }
}
