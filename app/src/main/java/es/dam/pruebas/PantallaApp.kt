package es.dam.pruebas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/*
 * La app de mentira y tus pruebas. Con el interruptor cambias la app buena por la rota.
 * NO hace falta tocar este fichero.
 */
@Composable
fun PantallaApp(nivel: Nivel) {
    val carpeta = LocalContext.current.filesDir
    var conFallos by remember { mutableStateOf(false) }
    var guardado by remember { mutableStateOf("") }
    var resultados by remember { mutableStateOf<List<Resultado>?>(null) }
    val version = if (conFallos) nivel.rota else nivel.buena

    LaunchedEffect(conFallos) {
        resultados = null
        guardado = ""
        resultados = withContext(Dispatchers.Default) { nivel.probar(version) }
    }

    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(nivel.app, style = MaterialTheme.typography.titleLarge)
            Text(nivel.regla, style = MaterialTheme.typography.bodyMedium)
            version.csv.lines().forEach { linea ->
                Row(Modifier.fillMaxWidth()) {
                    Text(linea.substringBefore(";"), Modifier.weight(1f))
                    Text(linea.substringAfter(";"), style = MaterialTheme.typography.titleSmall)
                }
            }
            HorizontalDivider()
            Row(
                Modifier.fillMaxWidth().toggleable(conFallos, role = Role.Switch) { conFallos = it },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(if (conFallos) "App ROTA: tiene 4 fallos" else "App buena: sin fallos", Modifier.weight(1f))
                Switch(conFallos, onCheckedChange = null)
            }
            val lista = resultados
            if (lista == null) {
                Text("Ejecutando tus pruebas…")
            } else {
                Text("Tus pruebas: ${lista.count { it.bien }} de ${lista.size} pasan", style = MaterialTheme.typography.titleMedium)
                Text(enLista(lista))
                if (conFallos && lista.any { it.bien }) {
                    Text("⚠️ La app está rota y hay pruebas que no se enteran", color = MaterialTheme.colorScheme.error)
                }
                Button(onClick = {
                    val fichero = File(carpeta, "informe-pruebas.md")
                    fichero.writeText(nivel.informe(lista))
                    guardado = fichero.readText()
                }) { Text("Guardar informe") }
            }
            if (guardado.isNotEmpty()) {
                Text("informe-pruebas.md", style = MaterialTheme.typography.titleSmall)
                Text(guardado)
            }
        }
    }
}
