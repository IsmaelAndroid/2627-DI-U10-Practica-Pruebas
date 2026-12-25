package es.dam.pruebas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/*
 * Prueba tus pruebas: tienen que pasar con la app buena y fallar con la rota.
 * NO hace falta tocar este fichero.
 */

private data class Revision(val nombre: String, val bien: Boolean, val detalle: String)

private fun revisar(nivel: Nivel): List<Revision> {
    val buena = nivel.probar(nivel.buena).map { it.bien }
    val rota = nivel.probar(nivel.rota).map { it.bien }
    fun detalle(i: Int, siNoLoVe: String) = if (!buena[i]) "falla con la app buena" else siNoLoVe

    // Volumen: ¿cuántos datos le pasa tu prueba a la app?
    var datos = 0
    nivel.volumen { lista -> datos = maxOf(datos, lista.size); 0 }
    val sinFicheros = nivel.seguridad(emptyMap())

    val informe = nivel.informe(listOf(Resultado("Prueba A", true), Resultado("Prueba B", false), Resultado("Prueba C", true)))
    return listOf(
        Revision("1 · Unitaria", buena[0] && !rota[0] && !nivel.unitaria { true },
            detalle(0, if (rota[0]) "no ve el fallo: prueba justo el límite, ${nivel.limite}" else "prueba también un número que no llega")),
        Revision("2 · Regresión", buena[1] && !rota[1], detalle(1, "no ve que la salida ha cambiado")),
        Revision("3 · Volumen", buena[2] && !rota[2] && datos >= 100_000,
            detalle(2, if (datos < 100_000) "datos usados: $datos. Tienen que ser 100000" else "no ve que la app va lenta")),
        Revision("4 · Seguridad", buena[3] && !rota[3] && !sinFicheros,
            detalle(3, if (rota[3]) "no ve la contraseña guardada" else "si no hay ficheros que mirar, no puede pasar")),
        Revision("5 · Informe", informe.startsWith("# ") && "2 de 3" in informe && "❌ Prueba B" in informe,
            when {
                !informe.startsWith("# ") -> "tiene que empezar por un título: # y un espacio"
                "2 de 3" !in informe -> "falta cuántas van bien, por ejemplo: 2 de 3"
                else -> "falta la lista de pruebas"
            }),
    )
}

@Composable
fun Comprobador(nivel: Nivel) {
    val revisiones by produceState<List<Revision>?>(null) {
        value = withContext(Dispatchers.Default) { revisar(nivel) }
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            val lista = revisiones
            if (lista == null) {
                Text("Comprobador: probando…", style = MaterialTheme.typography.titleMedium)
            } else {
                Text("Comprobador: ${lista.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
                lista.forEach {
                    Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                    if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
