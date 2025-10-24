package com.dam2.simoninterfaz

import android.util.Log
import androidx.lifecycle.MutableLiveData

class MyViewModel {

    private val TAG_LOG = "Juego"

    // Estado del juego y último botón pulsado
    val estadoLiveData: MutableLiveData<Estado> = MutableLiveData(Estado.INICIO)
    val ultimoBotonLiveData: MutableLiveData<Colores> = MutableLiveData()

    // Color secreto actual
    private var colorSecreto: Colores? = null

    init {
        Log.d(TAG_LOG, "Inicio del juego — Estado: ${estadoLiveData.value}")
        // Activamos botones para probar desde el principio
        estadoLiveData.value = Estado.ENTRADA
        elegirColorAleatorio()
    }

    /** Elige un color aleatorio y lo guarda */
    fun elegirColorAleatorio() {
        colorSecreto = Colores.entries.random()
        // Evitamos elegir el botón Start
        if (colorSecreto == Colores.CLASE_START) elegirColorAleatorio()
        else Log.d(TAG_LOG, "🎲 Color secreto elegido: ${colorSecreto?.txt}")
    }

    /** Se llama al pulsar cualquier botón de color */
    fun onBotonPulsado(color: Colores) {
        Log.d(TAG_LOG, "Click en ${color.txt}")
        ultimoBotonLiveData.value = color

        // Comprobamos si acierta
        comprobar(color)
    }

    /** Comprueba si el color pulsado coincide con el secreto */
    private fun comprobar(color: Colores) {
        if (color == colorSecreto) {
            Log.d(TAG_LOG, "✅ ¡Acertaste! Era ${colorSecreto?.txt?.uppercase()}")
            Datos.ronda++
        } else {
            Log.d(TAG_LOG, "❌ Fallaste. Era ${colorSecreto?.txt?.uppercase()}")
        }
        // Elegimos un nuevo color para la siguiente ronda
        elegirColorAleatorio()
    }

    /** Start y Stop del juego */
    fun empezarJuego() {
        Datos.ronda = 0
        estadoLiveData.value = Estado.ENTRADA
        Log.d(TAG_LOG, "Juego iniciado — elige un color")
        elegirColorAleatorio()
    }

    fun reiniciar() {
        Datos.ronda = 0
        estadoLiveData.value = Estado.INICIO
        Log.d(TAG_LOG, "Juego reiniciado a INICIO")
    }
}
