package com.example.torresdehanoi

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    private val torreInicial1 = mutableListOf(5, 4, 3, 2, 1)
    private val torreInicial2 = mutableListOf<Int>()
    private val torreInicial3 = mutableListOf<Int>()

    private val torre1 = mutableListOf<Int>()
    private val torre2 = mutableListOf<Int>()
    private val torre3 = mutableListOf<Int>()

    private lateinit var botonMover: Button
    private lateinit var botonTorre1: Button
    private lateinit var botonTorre2: Button
    private lateinit var botonTorre3: Button
    private lateinit var textViewTorre1: TextView
    private lateinit var textViewTorre2: TextView
    private lateinit var textViewTorre3: TextView
    private lateinit var botonReiniciar: Button

    // Limpiamos las listas
    private var torreOrigen: MutableList<Int>? = null
    private var torreDestino: MutableList<Int>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Definir variables de botones
        botonMover = findViewById(R.id.mover)
        botonTorre1 = findViewById(R.id.torre1)
        botonTorre2 = findViewById(R.id.torre2)
        botonTorre3 = findViewById(R.id.torre3)
        textViewTorre1 = findViewById(R.id.torre1TXT)
        textViewTorre2 = findViewById(R.id.torre2TXT)
        textViewTorre3 = findViewById(R.id.torre3TXT)
        botonReiniciar = findViewById(R.id.reiniciarJuego)

        // Agregar un evento a cada botón
        botonMover.setOnClickListener { moverDisco() }
        botonTorre1.setOnClickListener { seleccionarTorre(torre1) }
        botonTorre2.setOnClickListener { seleccionarTorre(torre2) }
        botonTorre3.setOnClickListener { seleccionarTorre(torre3) }
        botonReiniciar.setOnClickListener { reiniciarJuego() }

        inicializarJuego()
    }

    private fun inicializarJuego() {
        // Limpia las 3 torres
        torre1.clear()
        torre2.clear()
        torre3.clear()
        // Llena las torres con discos en su estado inicial
        torre1.addAll(torreInicial1)
        torre2.addAll(torreInicial2)
        torre3.addAll(torreInicial3)
        // Pone a las torres nulas para recibir valores al jugar
        torreOrigen = null
        torreDestino = null
        //
        actualizarInterfazDeTorres()
    }

    // Saber de qué torre se toma un disco y a qué torre se coloca //
    private fun seleccionarTorre(torre: MutableList<Int>) {
        // Si torreOrigen es nula, la establece como argumento
        if (torreOrigen == null) {
            torreOrigen = torre
            // Si torreOrigen se selecciona y es igual a la pasada, se deselecciona
        } else if (torreOrigen === torre) {
            torreOrigen = null
        } else {
            // torreDestino se establece como torre pasada
            torreDestino = torre
        }
    }

    // Saber si un movimiento de torreOrigen a torreDestino es válido //
    private fun esMovimientoValido(torreOrigen: MutableList<Int>, torreDestino: MutableList<Int>): Boolean {
        // Válido si torreOrigen no está vacía y torreDestino está vacía o
        // el disco superior en torreOrigen es más pequeño que el disco superior en torreDestino
        return torreOrigen.isNotEmpty() && (torreDestino.isEmpty() || torreOrigen.last() < torreDestino.last())
    }

    // Se llama cuando se intenta mover un disco de torreOrigen a torreDestino //
    private fun moverDisco() {
        // Verifica que ambas torres estén seleccionadas
        if (torreOrigen != null && torreDestino != null) {
            // Verifica si el movimiento es válido
            if (esMovimientoValido(torreOrigen!!, torreDestino!!)) {
                // Se quita el disco de torreOrigen
                val disco = torreOrigen!!.removeAt(torreOrigen!!.size - 1)
                // y se agrega a torreDestino
                torreDestino!!.add(disco)
                // Se actualiza para reflejar cambios
                actualizarInterfazDeTorres()
                // Verifica si ha ganado
                comprobarCondicionDeVictoria()
            } else {
                // Si el movimiento no es válido, muestra un mensaje de error
                Toast.makeText(this, "Movimiento no válido", Toast.LENGTH_SHORT).show()
            }
            // Limpia las torres de origen y destino después del movimiento
            torreOrigen = null
            torreDestino = null
        } else {
            // Si no hay torres seleccionadas, se muestra un mensaje de error
            Toast.makeText(this, "Selecciona una torre de origen y una torre de destino", Toast.LENGTH_SHORT).show()
        }
    }

    // Muestra el contenido de "torre1", "torre2", y "torre3" en elementos de texto en la interfaz //
    private fun actualizarInterfazDeTorres() {
        textViewTorre1.text = towerToString(torre1)
        textViewTorre2.text = towerToString(torre2)
        textViewTorre3.text = towerToString(torre3)
    }

    // Verifica si todas las fichas están en la torre 3 //
    private fun comprobarCondicionDeVictoria() {
        if (torre3.size == 5) {
            // Muestra mensaje de que ha ganado el juego
            Toast.makeText(this, "¡Felicidades! Has ganado el juego.", Toast.LENGTH_LONG).show()
        }
    }

    // Convierte el contenido de una torre (una lista de enteros) en una cadena de texto separada por comas para mostrar en la interfaz //
    private fun towerToString(tower: MutableList<Int>): String {
        return tower.joinToString(", ")
    }

    // Función para reiniciar el juego //
    private fun reiniciarJuego() {
        inicializarJuego()
    }
}