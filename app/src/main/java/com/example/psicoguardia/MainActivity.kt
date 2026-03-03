package com.example.psicoguardia

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import com.example.psicoguardia.ui.theme.PantallaPrincipal
import com.example.psicoguardia.ui.theme.PsicoGuardiaTheme

class MainActivity : ComponentActivity() {

    private val permisosLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result ->
            // Denegación de permisos
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        solicitarPermisos()

        setContent {
            PsicoGuardiaTheme {
                PantallaPrincipal(this)
            }
        }
    }

    private fun solicitarPermisos() {
        permisosLauncher.launch(
            arrayOf(
                Manifest.permission.READ_PHONE_STATE,
                Manifest.permission.READ_CALL_LOG,
                Manifest.permission.SEND_SMS
            )
        )
    }
}
