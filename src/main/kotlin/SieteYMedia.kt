import recursos.Baraja;
import recursos.Carta;

class SieteYMedia {

    private val baraja = Baraja()
    private val cartasJugador = mutableListOf<Carta>()
    private val cartasBanca = mutableListOf<Carta>()

    init {
        baraja.barajar()
    }

    fun valorJugador(): Double = valorCartas(cartasJugador)

    fun pedirCartaJugador(): Carta {
        val carta = baraja.darCartas(1).first()
        cartasJugador.add(carta)
        return carta
    }

    fun pedirCartaBanca(): Carta {
        val carta = baraja.darCartas(1).first()
        cartasBanca.add(carta)
        return carta
    }

    private fun valorCartas(cartas: List<Carta>): Double =
        cartas.sumOf {
            if (it.numero > 7) 0.5 else it.numero.toDouble()
        }

    fun valorBanca(): Double = valorCartas(cartasBanca)

    fun getCartasJugador(): List<Carta> = cartasJugador
    fun getCartasBanca(): List<Carta> = cartasBanca

    fun jugadorSeHaPasado(): Boolean = valorJugador() > 7.5
    fun bancaSeHaPasado(): Boolean = valorBanca() > 7.5

    fun bancaDebePedir(): Boolean =
        valorBanca() < valorJugador()

}