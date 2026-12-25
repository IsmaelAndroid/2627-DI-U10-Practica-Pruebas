package es.dam.pruebas

import kotlin.system.measureTimeMillis

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en una app del tiempo: con 40,0 grados o más, hay
 *  alerta de calor. Ahora solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe la tuya.
 */

// La salida buena, copiada de cuando la app funcionaba. No se toca.
const val lineaBaseRojo = "40.0;ALERTA\n28.5;NORMAL\n41.5;ALERTA"

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · PRUEBA UNITARIA
//  💡 PISTA: ¿con qué número exacto empieza la alerta?
//  💡 PISTA: ¿y con uno que se queda a una décima?
// ───────────────────────────────────────────────────────────────────
fun rojoUnitaria(hayAlerta: (Double) -> Boolean): Boolean {
    return true // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · PRUEBA DE REGRESIÓN
//  💡 PISTA: ¿con qué se compara la salida de ahora? Está más arriba.
// ───────────────────────────────────────────────────────────────────
fun rojoRegresion(salida: String): Boolean {
    return salida.isNotEmpty() // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · PRUEBA DE VOLUMEN
//  El plan dice: 100.000 temperaturas en menos de 1 segundo.
//  💡 PISTA: son tres líneas: crear los datos, medir y comparar.
//  💡 PISTA: hay una función que inventa datos y otra que mide en
//           milisegundos. Las dos empiezan por m.
// ───────────────────────────────────────────────────────────────────
fun rojoVolumen(cuenta: (List<Double>) -> Int): Boolean {
    return true // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 4 · PRUEBA DE SEGURIDAD
//  💡 PISTA: se tienen que cumplir dos cosas: que haya ficheros y que
//           ninguno guarde una "contraseña".
//  💡 PISTA: los textos de los ficheros están en ficheros.values
// ───────────────────────────────────────────────────────────────────
fun rojoSeguridad(ficheros: Map<String, String>): Boolean {
    return true // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 5 · INFORME
//  Tiene que quedar así:
//      # Informe de pruebas
//      3 de 4 correctas
//      - ✅ Unitaria
//      ...
//  💡 PISTA: los números no se escriben a mano: se cuentan.
//  💡 PISTA: la lista ya sabe hacerla enLista().
// ───────────────────────────────────────────────────────────────────
fun rojoInforme(resultados: List<Resultado>): String {
    return "Todo correcto" // ✍️ borra esta línea
}
