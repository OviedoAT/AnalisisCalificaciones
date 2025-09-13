package com.example.analisiscalificaciones

class analizadorCalificaciones {

    val calificaciones = mutableListOf<Float>()

    fun agregarCal(cal: Float) {
        calificaciones.add(cal)
    }

    fun calcularProm(): Float {
        return calificaciones.average().toFloat()
    }

    fun contadorApro(): Int {
        return calificaciones.count { it >= 7.0f }
    }

    fun contadorRepro(): Int {
        return calificaciones.count { it < 7.0f }
    }

    fun obtenerCalMax(): Float? {
        return calificaciones.maxOrNull()
    }

    fun obtenerCalMin(): Float? {
        return calificaciones.minOrNull()
    }
}