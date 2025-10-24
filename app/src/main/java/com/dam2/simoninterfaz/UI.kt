package com.dam2.simoninterfaz

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Observer
import androidx.lifecycle.compose.LocalLifecycleOwner

/**
 * Interfaz principal, muy parecida a la tuya.
 * CLAVE: Observer clásico (sin observeAsState) para loguear qué botón se pulsó.
 */
@Composable
fun IU(mvm: MyViewModel) {
    val lifecycleOwner = LocalLifecycleOwner.current

    // OBSERVER: cada vez que cambie ultimoBotonLiveData, logueamos
    DisposableEffect(Unit) {
        val obs = Observer<Colores> { color ->
            if (color != null) {
                Log.d("Observer", "Observer detectó: ${color.txt}")
            }
        }
        mvm.ultimoBotonLiveData.observe(lifecycleOwner, obs)
        onDispose { mvm.ultimoBotonLiveData.removeObserver(obs) }
    }

    Surface(
        color = Color(0xFF4929B4),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Score(puntuacion = Datos.ronda)

            Column {
                Row {
                    Boton(mvm, Colores.CLASE_ROJO)
                    Boton(mvm, Colores.CLASE_AZUL)
                }
                Row {
                    Boton(mvm, Colores.CLASE_VERDE)
                    Boton(mvm, Colores.CLASE_AMARILLO)
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                BotonStartStop(mvm)
            }
        }
    }
}

/** Muestra la puntuación o ronda actual (igual que lo tenías) */
@Composable
fun Score(puntuacion: Int) {
    Row(
        modifier = Modifier.padding(26.dp)
    ) {
        Text(
            text = "Ronda: $puntuacion",
            color = Color.White,
            fontSize = 36.sp
        )
    }
}

/** Botones de colores — MUY parecido a tu código original */
@Composable
fun Boton(mvm: MyViewModel, enum_color: Colores) {
    // Habilita/deshabilita según el estado actual (sin observeAsState)
    val lifecycleOwner = LocalLifecycleOwner.current

    // Por simplicidad y evitar más observers, leemos una vez el estado actual:
    // Si quieres reactividad total, puedes replicar el patrón de DisposableEffect con Observer de estadoLiveData.
    val enabled = mvm.estadoLiveData.value?.boton_activo ?: false

    Spacer(modifier = Modifier.size(10.dp))
    Button(
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(containerColor = enum_color.color),
        onClick = { mvm.onBotonPulsado(enum_color) },
        modifier = Modifier
            .size(160.dp, 100.dp)
            .padding(10.dp)
    ) {
        Text(text = enum_color.txt, fontSize = 22.sp, color = Color.Black)
    }
}

/** Botón Start / Stop (opcional, lo dejo simple) */
@Composable
fun BotonStartStop(mvm: MyViewModel) {
    Spacer(modifier = Modifier.height(20.dp))
    Button(
        onClick = {
            val estado = mvm.estadoLiveData.value ?: Estado.INICIO
            if (estado == Estado.INICIO || estado == Estado.FINALIZAD) mvm.empezarJuego()
            else mvm.reiniciar()
        },
        colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta),
        modifier = Modifier
            .size(200.dp, 80.dp)
            .padding(10.dp)
    ) {
        val estado = mvm.estadoLiveData.value ?: Estado.INICIO
        val texto = if (estado == Estado.INICIO || estado == Estado.FINALIZAD) "START" else "STOP"
        Text(text = texto, fontSize = 26.sp, color = Color.White)
    }
}

/** Preview */
@Preview(showBackground = true)
@Composable
fun IUPreview() {
    Surface(color = Color(0xFF4929B4), modifier = Modifier.fillMaxSize()) {
        IU(MyViewModel())
    }
}
