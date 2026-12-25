package es.dam.pruebas

import kotlin.random.Random

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** Lo que ha salido en una prueba. */
data class Resultado(val nombre: String, val bien: Boolean)

/** Una línea por prueba: «- ✅ Unitaria», «- ❌ Volumen»… */
fun enLista(resultados: List<Resultado>): String =
    resultados.joinToString("\n") { (if (it.bien) "- ✅ " else "- ❌ ") + it.nombre }

/** Muchos números inventados. La semilla fija (2026) hace que salgan siempre los mismos. */
fun muchosDatos(cuantos: Int): List<Double> {
    val azar = Random(2026)
    return List(cuantos) { azar.nextInt(0, 1001) / 10.0 }
}

/** Una versión de la app que se prueba: puede ser la buena o la rota. */
class Version(
    val cumple: (Double) -> Boolean,
    val csv: String,
    val cuenta: (List<Double>) -> Int,
    val ficheros: Map<String, String>,
)

/** Un nivel de la práctica: una app de mentira y las cinco funciones que escribes tú. */
class Nivel(
    val nombre: String,
    val app: String,
    val regla: String,
    val limite: Double,
    val si: String,
    val no: String,
    val muestra: List<Double>,
    val unitaria: ((Double) -> Boolean) -> Boolean,
    val regresion: (String) -> Boolean,
    val volumen: ((List<Double>) -> Int) -> Boolean,
    val seguridad: (Map<String, String>) -> Boolean,
    val informe: (List<Resultado>) -> String,
) {
    private fun csv(cumple: (Double) -> Boolean) =
        muestra.joinToString("\n") { "$it;" + if (cumple(it)) si else no }

    private val cumpleBien = { x: Double -> x >= limite }
    private val cumpleMal = { x: Double -> x > limite } // el fallo: falta el =

    /** La app que funciona. */
    val buena = Version(
        cumpleBien, csv(cumpleBien), { datos -> datos.count(cumpleBien) },
        mapOf("ajustes.txt" to "tema=oscuro", "usuario.txt" to "nombre=Ana"),
    )

    /** La misma app con cuatro fallos, uno para cada prueba. */
    val rota = Version(
        cumpleMal, csv(cumpleMal), { datos -> Thread.sleep(1500); datos.count(cumpleMal) },
        mapOf("ajustes.txt" to "tema=oscuro", "usuario.txt" to "nombre=Ana, contraseña=1234"),
    )

    /** Pasa tus cuatro pruebas a una versión de la app. */
    fun probar(v: Version) = listOf(
        Resultado("Unitaria", unitaria(v.cumple)),
        Resultado("Regresión", regresion(v.csv)),
        Resultado("Volumen", volumen(v.cuenta)),
        Resultado("Seguridad", seguridad(v.ficheros)),
    )
}
