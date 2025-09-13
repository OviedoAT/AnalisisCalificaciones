package com.example.analisiscalificaciones

fun main() {
    val comparador = analizadorCalificaciones()

    println("Introduce 7 calificaciones:")

    for (i in 1..7) {
        print("Calificacion num ${i}: ")
        val cal = readln().toFloat()
        comparador.agregarCal(cal)
    }

    println("Resultados:")

    val prom = comparador.calcularProm()
    println("Promedio final: ${prom}")

    val apro = comparador.contadorApro()
    println("Cantidad de materias aprobadas: ${apro}")

    val repro = comparador.contadorRepro()
    println("Cantidad de materias reprobadas: ${repro}")

    val calMax = comparador.obtenerCalMax()
    println("Nota Máxima: ${calMax}")

    val calMin = comparador.obtenerCalMin()
    println("Nota Mínima: ${calMin}")
}