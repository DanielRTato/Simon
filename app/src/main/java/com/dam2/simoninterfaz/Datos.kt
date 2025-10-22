package com.dam2.simoninterfaz

import android.R
import androidx.compose.ui.graphics.Color

/**
 * Clase para almacenar los datos del juego
 * @property ronda Número de ronda actual
 * @property secuencia Secuencia de colores
 * @property secuenciaUsuario Secuencia de colores introducida por el usuario
 * @property record Record de puntuación
 * @property estado Estado del juego
 */
object Datos {
    var ronda = 0
    var secuencia = mutableListOf<Int>()
    var secuenciaUsuario = mutableListOf<Int>()
    var record = 0
    var estado = Estado.INICIO
}

/**
 * Enum con los estados del juego
 *
 */

enum class Estado {
    INICIO,
    SECUENCIA,
    ESPERANDO,
    ENTRADA,
    COMPROBANDO,
    FINALIZADO
}

/**
 * Colores utilizados
 */

enum class Colores(val color: Color, val txt: String) {
    CLASE_ROJO(color = Color(0xFF770505), txt = "roxo"),
    CLASE_VERDE(color = Color(0xFF0C8DC7), txt = "verde"),
    CLASE_AZUL(color = Color(0xFF4CAF50), txt = "azul"),
    CLASE_AMARILLO(color = Color(0xFFD5BE23), txt = "melo")
}