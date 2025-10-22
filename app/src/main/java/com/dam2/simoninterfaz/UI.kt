package com.dam2.simoninterfaz

import android.R.id.bold
import android.util.Log
import androidx.annotation.ContentView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun IU() {
    Botonera()
    Score(puntuacion = 0)
}

@Composable
fun Score(puntuacion: Int) {
    Row(
        modifier = Modifier
            .padding(26.dp)
    ) {
        Text(
            text = "Score: $puntuacion",
            color = Color.White,
            fontSize = 44.sp
        )

    }
}

/**
 * Botones de colores
 */
@Composable
fun Botonera() {
    Column( modifier = Modifier
            .fillMaxSize()
        .padding(10.dp),
    verticalArrangement = Arrangement.SpaceBetween
    ) {
       Row {

       }


        Row () {

            Boton(Colores.CLASE_ROJO)
            Boton(Colores.CLASE_AZUL)

            }
        Row {
            Boton(Colores.CLASE_VERDE)
            Boton(Colores.CLASE_AMARILLO)
        }
        Row {

        }
    }

}

@Composable
fun Boton(enum_color: Colores) {
    Button(
        // utilizamos el color del enum
        colors =  ButtonDefaults.buttonColors(containerColor = enum_color.color),
        onClick = { Log.d("Juego","Click en ${enum_color.txt}!") },
        modifier = Modifier
            .size((200).dp, (100).dp)
            .padding(15.dp),



    ) {
        // utilizamos el texto del enum
        Text(text = enum_color.txt, fontSize = 30.sp, color = Color.Black)
    }
}
/**
 * Preview de la interfaz de usuario
 */

@Preview(showBackground = true)
@Composable
fun IUPreview() {
    Surface(color = Color(0xFF4929B4), modifier = Modifier.fillMaxSize()) {
        IU()
    }

}