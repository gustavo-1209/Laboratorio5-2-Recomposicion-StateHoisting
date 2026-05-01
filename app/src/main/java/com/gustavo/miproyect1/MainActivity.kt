package com.gustavo.miproyect1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    SmartHome()
                }
            }
        }
    }
}

@Composable
fun SmartHome() {
    Log.d("RECOMPOSE", "DIBUJANDO PADRE (SmartHome)")

    // Estado principal: controla si la bombilla está encendida o apagada.
    var isLightOn by remember { mutableStateOf(false) }

    // Estado independiente para el reto de refrescar la interfaz.
    var refreshCounter by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Centro de Control Domótico",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        LightBulb(isOn = isLightOn)

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Interruptor Principal")

            Switch(
                checked = isLightOn,
                onCheckedChange = { isLightOn = it }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                refreshCounter++
                Log.d("RECOMPOSE", "BOTÓN REFRESCAR UI PRESIONADO: $refreshCounter")
            }
        ) {
            Text(text = "Refrescar UI")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Actualizaciones de UI: $refreshCounter",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (isLightOn) {
                "Estado: Luz encendida"
            } else {
                "Estado: Luz apagada"
            },
            color = if (isLightOn) Color(0xFFFFC107) else Color.Gray,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun LightBulb(isOn: Boolean) {
    Log.d("RECOMPOSE", "DIBUJANDO HIJO (LightBulb)")

    Icon(
        imageVector = Icons.Default.Star,
        contentDescription = "Bombilla",
        modifier = Modifier.size(120.dp),
        tint = if (isOn) Color.Yellow else Color.Gray
    )
}