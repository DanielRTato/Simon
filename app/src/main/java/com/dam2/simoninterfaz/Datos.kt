package com.dam2.simoninterfaz

import androidx.compose.ui.graphics.Color

/**
 * Clase para almacenar los datos del juego
 * (idéntica a tu planteamiento, solo corrijo textos mínimos)
 */
object Datos {
    var ronda = 0
    var secuencia = mutableListOf<Int>()
    var secuenciaUsuario = mutableListOf<Int>()
    var record = 0
    var estado = Estado.INICIO
    var numero = 0
}

/**
 * Enum con los estados del juego
 * (mantenemos tus estados; activamos botones solo en ENTRADA)
 */
enum class Estado(val start_activo: Boolean, val boton_activo: Boolean) {
    INICIO(start_activo = true,  boton_activo = false),
    GENERANDONUM(start_activo = false, boton_activo = false),
    ADIVINAND(start_activo = false, boton_activo = true),
    SECUENCIA(start_activo = false, boton_activo = false),
    ESPERANDO(start_activo = false, boton_activo = false),
    ENTRADA(start_activo = false, boton_activo = true),
    COMPROBANDO(start_activo = false, boton_activo = false),
    FINALIZAD(start_activo = true,  boton_activo = false)
}

/**
 * Colores utilizados (mantenemos nombres muy parecidos a los tuyos)
 */
enum class Colores(val color: Color, val txt: String) {
    CLASE_ROJO(color = Color(0xFF770505), txt = "rojo"),
    CLASE_VERDE(color = Color(0xFF0C8DC7), txt = "verde"),
    CLASE_AZUL(color = Color(0xFF4CAF50), txt = "azul"),
    CLASE_AMARILLO(color = Color(0xFFD5BE23), txt = "amarillo"),
    CLASE_START(color = Color.Magenta, txt = "Start")
}
