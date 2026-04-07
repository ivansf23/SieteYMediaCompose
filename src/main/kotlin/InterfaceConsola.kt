import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import recursos.Carta

@Composable
fun InterfaceConsola() {
    val juego = remember { SieteYMedia() }

    var cartasJugador by remember { mutableStateOf(listOf<Carta>()) }
    var valorJugador by remember { mutableStateOf(0.0) }
    var cartasBanca by remember { mutableStateOf(listOf<Carta>()) }
    var valorBanca by remember { mutableStateOf("?") }
    var mensajeFinal by remember { mutableStateOf("") }
    var juegoTerminado by remember { mutableStateOf(false) }

    // Primera carta automática al arrancar
    LaunchedEffect(Unit) {
        juego.pedirCartaJugador()
        cartasJugador = juego.getCartasJugador().toList()
        valorJugador = juego.valorJugador()
    }

    Column(modifier = Modifier.padding(20.dp).fillMaxSize()) {
        Text(text = "SIETE Y MEDIA", fontSize = 32.sp)

        Spacer(modifier = Modifier.height(12.dp))
        Divider(color = Color.LightGray, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // SECCIÓN JUGADOR
        Text("Tus cartas: ${cartasJugador.joinToString(", ")}", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Valor: $valorJugador", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(16.dp))
        Divider(color = Color.LightGray, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // SECCIÓN BANCA
        Text("Cartas banca: ${if (cartasBanca.isEmpty()) "?" else cartasBanca.joinToString(", ")}", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Valor banca: $valorBanca", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(16.dp))
        Divider(color = Color.LightGray, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // VALOR INFERIOR (Mismo tamaño que el mensaje de victoria/derrota)
        if (!juegoTerminado) {
            Text("Valor de tus cartas: $valorJugador", fontSize = 22.sp)
        }

        // MENSAJE FINAL (Aparece al terminar)
        if (mensajeFinal.isNotEmpty()) {
            Text(mensajeFinal, fontSize = 22.sp)
        }

        Spacer(modifier = Modifier.height(25.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    juego.pedirCartaJugador()
                    cartasJugador = juego.getCartasJugador().toList()
                    valorJugador = juego.valorJugador()

                    if (juego.jugadorSeHaPasado()) {
                        mensajeFinal = "Te pasaste, gana la banca"
                        juegoTerminado = true
                    }
                },
                enabled = !juegoTerminado,
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF6200EE))
            ) {
                Text("Pedir carta", color = Color.White, fontSize = 16.sp)
            }

            Button(
                onClick = {
                    while (juego.bancaDebePedir()) {
                        juego.pedirCartaBanca()
                    }
                    cartasBanca = juego.getCartasBanca().toList()
                    valorBanca = juego.valorBanca().toString()

                    mensajeFinal = if (juego.bancaSeHaPasado()) {
                        "Banca se pasó. ¡Ganas tú!"
                    } else {
                        "Gana la banca"
                    }
                    juegoTerminado = true
                },
                enabled = !juegoTerminado,
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF6200EE))
            ) {
                Text("Plantarse", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}