package es.dam.pruebas

import kotlin.system.measureTimeMillis

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Una app de notas ya tiene pruebas, pero no sirven: dicen que todo va
 *  bien aunque la app esté rota. Hay que arreglar 5 cosas.
 *  Cada prueba devuelve true (pasa) o false (falla).
 *
 *    1. Lee qué falla. En la app, activa el interruptor para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

// La salida buena, copiada de cuando la app funcionaba. No se toca.
const val lineaBaseVerde = "7.5;APTO\n4.0;NO APTO\n5.0;APTO"

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · PRUEBA UNITARIA (una pieza sola)
//  QUÉ FALLA: devuelve true sin probar nada.
//  LA REGLA:  prueba justo el límite, y también un número que no llega.
//             Los fallos suelen estar en el límite.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return aprueba(5.0) && !aprueba(4.9)
//
//  Se lee: «con un 5,0 aprueba y con un 4,9 no».
// ───────────────────────────────────────────────────────────────────
fun verdeUnitaria(aprueba: (Double) -> Boolean): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · PRUEBA DE REGRESIÓN (¿se ha roto algo que funcionaba?)
//  QUÉ FALLA: solo mira que la salida no esté vacía.
//  LA REGLA:  se compara la salida de ahora con la línea base, que es la
//             salida buena guardada.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return salida == lineaBaseVerde
// ───────────────────────────────────────────────────────────────────
fun verdeRegresion(salida: String): Boolean {
    return salida.isNotEmpty()
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · PRUEBA DE VOLUMEN (¿aguanta muchos datos?)
//  QUÉ FALLA: no usa ningún dato ni mide el tiempo.
//  LA REGLA:  muchos datos y un límite de tiempo escrito: 100.000 notas
//             en menos de 1 segundo (1000 milisegundos).
//
//  ✅ SOLUCIÓN · cambia la línea del return por estas:
//
//    val notas = muchosDatos(100_000)
//    val ms = measureTimeMillis { cuenta(notas) }
//    return ms < 1000
//
//  measureTimeMillis dice cuánto tarda lo que hay entre las llaves.
// ───────────────────────────────────────────────────────────────────
fun verdeVolumen(cuenta: (List<Double>) -> Int): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟢 4 · PRUEBA DE SEGURIDAD (¿qué guarda la app en el móvil?)
//  QUÉ FALLA: no mira los ficheros.
//  LA REGLA:  ningún fichero guarda contraseñas a la vista. Y si no hay
//             ficheros, no se ha revisado nada: la prueba no pasa.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return ficheros.isNotEmpty() && ficheros.values.none { "contraseña" in it }
//
//  none significa «ninguno»: ningún texto contiene esa palabra.
// ───────────────────────────────────────────────────────────────────
fun verdeSeguridad(ficheros: Map<String, String>): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · INFORME (lo escribe la propia app)
//  QUÉ FALLA: dice «Todo correcto» siempre, aunque haya fallos.
//  LA REGLA:  el informe sale de los resultados reales, también los malos.
//
//  ✅ SOLUCIÓN · cambia la línea del return por estas:
//
//    val bien = resultados.count { it.bien }
//    return "# Informe de pruebas\n$bien de ${resultados.size} correctas\n${enLista(resultados)}"
//
//  # es un título en Markdown y \n es un salto de línea.
// ───────────────────────────────────────────────────────────────────
fun verdeInforme(resultados: List<Resultado>): String {
    return "Todo correcto"
}
