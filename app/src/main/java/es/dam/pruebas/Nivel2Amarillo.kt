package es.dam.pruebas

import kotlin.system.measureTimeMillis

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en una tienda: con 30,0 € o más, el envío es gratis.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

// La salida buena, copiada de cuando la app funcionaba. No se toca.
const val lineaBaseAmarillo = "12.5;DE PAGO\n30.0;GRATIS\n45.0;GRATIS"

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · PRUEBA UNITARIA
//  PASOS:
//    1. Borra true y llama a envioGratis con el límite: 30.0
//    2. Detrás, escribe && para añadir otra comprobación.
//    3. Llama a envioGratis con 29.9 y pon una ! delante: «no es gratis».
// ───────────────────────────────────────────────────────────────────
fun amarilloUnitaria(envioGratis: (Double) -> Boolean): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · PRUEBA DE REGRESIÓN
//  PASOS:
//    1. Borra .isNotEmpty() y deja solo salida.
//    2. Compárala con lineaBaseAmarillo. «Igual que» se escribe ==
// ───────────────────────────────────────────────────────────────────
fun amarilloRegresion(salida: String): Boolean {
    return salida.isNotEmpty()
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · PRUEBA DE VOLUMEN
//  PASOS:
//    1. Encima del return, crea val precios con muchosDatos(100_000)
//    2. Debajo, crea val ms con measureTimeMillis { } y, entre las
//       llaves, llama a cuenta con los precios.
//    3. En el return, cambia true por: ms es menor que 1000.
// ───────────────────────────────────────────────────────────────────
fun amarilloVolumen(cuenta: (List<Double>) -> Int): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟡 4 · PRUEBA DE SEGURIDAD
//  PASOS:
//    1. Borra true y comprueba que hay algo que mirar:
//       ficheros.isNotEmpty()
//    2. Detrás, escribe && y ficheros.values, que son los textos.
//    3. Añade .none { } y, entre las llaves, "contraseña" in it
// ───────────────────────────────────────────────────────────────────
fun amarilloSeguridad(ficheros: Map<String, String>): Boolean {
    return true
}

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · INFORME
//  PASOS:
//    1. Encima del return, crea val bien: cuenta los resultados buenos
//       con resultados.count { it.bien }
//    2. En el return, empieza el texto con el título: # Informe de pruebas
//    3. Escribe \n y después: $bien de ${resultados.size} correctas
//    4. Escribe otro \n y después la lista: ${enLista(resultados)}
//    Todo el texto va dentro de las mismas comillas.
// ───────────────────────────────────────────────────────────────────
fun amarilloInforme(resultados: List<Resultado>): String {
    return "Todo correcto"
}
