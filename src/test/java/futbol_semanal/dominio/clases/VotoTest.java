package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.clases.Cancha;
import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.clases.Partido;
import futbol_semanal.dominio.clases.Voto;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.VotoInvalidoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;


public class VotoTest {

    private Partido partidoTest;
    private Jugador jugadorTest;
    private Jugador jugadorTest1;

    @BeforeEach
    void setUp() {
        Cancha canchaTest1 = new Cancha("canchaTest1", "dirTest1", EnumTipoPartido.FUTBOL_5);
        LocalDateTime fechaHora = LocalDateTime.now();
        partidoTest = new Partido(1, fechaHora.plusHours(1), canchaTest1);
        jugadorTest = new Jugador("Lucho", EnumPosiciones.DELANTERO);
        jugadorTest1 = new Jugador("Chamber", EnumPosiciones.DEFENSA);
        partidoTest.registrarJugadorEnEquipo(jugadorTest, true);
        partidoTest.registrarJugadorEnEquipo(jugadorTest1, false);
    }

    @Test
    void valorDeVotoEnRango() {
        assertThrows(VotoInvalidoException.class, () -> new Voto(jugadorTest, jugadorTest1, partidoTest, 0));
        assertThrows(VotoInvalidoException.class, () -> new Voto(jugadorTest, jugadorTest1, partidoTest, -1));
        assertThrows(VotoInvalidoException.class, () -> new Voto(jugadorTest, jugadorTest1, partidoTest, 11));
    }

    @Test
    void noSePuedeVotarASiMismo() {
        assertThrows(VotoInvalidoException.class, () -> new Voto(jugadorTest, jugadorTest, partidoTest, 4));
    }

    @Test
    void votosEnLosBordesSonValidos() {
        assertDoesNotThrow(() -> new Voto(jugadorTest, jugadorTest1, partidoTest, 1));
        assertDoesNotThrow(() -> new Voto(jugadorTest, jugadorTest1, partidoTest, 10));
    }
}
