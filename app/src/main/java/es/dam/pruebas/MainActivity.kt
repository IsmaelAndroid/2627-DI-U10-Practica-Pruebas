package es.dam.pruebas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Las tres pestañas de la práctica. NO hace falta tocar este fichero.
 * Tu trabajo está en Nivel1Verde.kt, Nivel2Amarillo.kt y Nivel3Rojo.kt.
 */
private val niveles = listOf(
    Nivel(
        "🟢 Verde", "Notas", "Con un 5,0 o más, apruebas.", 5.0, "APTO", "NO APTO", listOf(7.5, 4.0, 5.0),
        ::verdeUnitaria, ::verdeRegresion, ::verdeVolumen, ::verdeSeguridad, ::verdeInforme,
    ),
    Nivel(
        "🟡 Amarillo", "Tienda", "Con 30,0 € o más, el envío es gratis.", 30.0, "GRATIS", "DE PAGO", listOf(12.5, 30.0, 45.0),
        ::amarilloUnitaria, ::amarilloRegresion, ::amarilloVolumen, ::amarilloSeguridad, ::amarilloInforme,
    ),
    Nivel(
        "🔴 Rojo", "El tiempo", "Con 40,0 grados o más, hay alerta de calor.", 40.0, "ALERTA", "NORMAL", listOf(40.0, 28.5, 41.5),
        ::rojoUnitaria, ::rojoRegresion, ::rojoVolumen, ::rojoSeguridad, ::rojoInforme,
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { AppPruebas() } }
    }
}

@Composable
fun AppPruebas() {
    var elegido by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            PrimaryTabRow(selectedTabIndex = elegido) {
                niveles.forEachIndexed { i, nivel ->
                    Tab(selected = elegido == i, onClick = { elegido = i }, text = { Text(nivel.nombre) })
                }
            }
            key(elegido) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Comprobador(niveles[elegido])
                    PantallaApp(niveles[elegido])
                }
            }
        }
    }
}
