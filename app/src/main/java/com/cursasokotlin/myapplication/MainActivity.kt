package com.cursasokotlin.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaboratorioQA()
        }
    }
}

@Preview
@Composable
fun LaboratorioQA() {
    var inputDelUsuario by remember { mutableStateOf("") }
    var mensajeDelSistema by remember { mutableStateOf("Esperando ataque...") }
    var colorDelMensaje by remember { mutableStateOf(Color.Gray) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E))
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = "Laboratorio QA Bank",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 40.dp)
        )
        Text(
            text = "Ingresa un saldo (o intenta romper la app con letras/simbolos)",
            color = Color.LightGray,
            fontSize = 16.sp
        )
        OutlinedTextField(
            value = inputDelUsuario,
            onValueChange = { nuevoTexto -> inputDelUsuario = nuevoTexto },
            label = { Text("Escribe Aquí...") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White,
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color.Red
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                // QA: Sanitización del input para evitar que espacios invisibles
                // o saltos de línea (Enters) generen falsos positivos.
                val textoLimpio = inputDelUsuario.trim()
                // Prevención: Validamos si el campo quedó vacío antes de intentar cualquier conversión matemática.
                if (textoLimpio.isEmpty()) {
                    mensajeDelSistema = "⚠\uFE0F CUIDADO: El campo está vacío. Ingresa un número."
                    colorDelMensaje = Color(0xFFFFA500)
                } else {
                    // Seguridad: Encapsulamos la conversión a Double dentro de un runCatching.
                    // Esto evita un "Crash" (NumberFormatException) si el usuario logra inyectar letras o símbolos.
                    val resultadoMision = runCatching {
                        textoLimpio.toDouble()
                    }

                    if (resultadoMision.isSuccess) {
                        val saldoFinal = resultadoMision.getOrDefault(0.0)
                        mensajeDelSistema = $$"✅ ÉXITO: Saldo procesado: $$${saldoFinal}"
                        Green.also { colorDelMensaje = it }
                    } else {
                        // Manejo de Errores: Extraemos el mensaje real del fallo para propósitos de debugging.
                        val errorReal = resultadoMision.exceptionOrNull()?.message
                        mensajeDelSistema =
                            "ATAQUE BLOQUEADO.\nEl usuario intentó meter No Números.\nError interno: $errorReal"
                        colorDelMensaje = Color(0xFFFF5252)
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Lanzar Ataque", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black)
                .padding(16.dp)
        ) {
            Text(
                text = "ESTADO DEL SISTEMA",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = mensajeDelSistema,
                color = colorDelMensaje,
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }

}


