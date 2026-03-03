package com.example.psicoguardia.ui.theme

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaPrincipal(context: Context) {
    val prefs = remember { context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE) }
    
    var numero by remember { mutableStateOf(prefs.getString("numeroPaciente", "") ?: "") }
    var mensaje by remember { mutableStateOf(prefs.getString("mensajeAutomatico", "") ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Configuración PsicoGuardia",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = numero,
            onValueChange = { numero = it },
            label = { Text("Número del paciente (ej: +52...)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = mensaje,
            onValueChange = { mensaje = it },
            label = { Text("Mensaje de respuesta automática") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (numero.isNotBlank() && mensaje.isNotBlank()) {
                    prefs.edit()
                        .putString("numeroPaciente", numero)
                        .putString("mensajeAutomatico", mensaje)
                        .apply()
                    Toast.makeText(context, "Configuración guardada correctamente", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Por favor completa ambos campos", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar configuración")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "La aplicación responderá automáticamente cuando este número llame.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}
