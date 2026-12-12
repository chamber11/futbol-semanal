package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumPosiciones;
import dominio.enums.EnumTipoPartido;
import excepciones.NoAgregaJugadorException;
import excepciones.VotoInvalidoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class PartidoTest {

    Cancha canchaTest1;
    Partido partidoPendiente;
    Jugador jugadorTest;
    Jugador jugadorTest1;

    @BeforeEach
    void setUp() {
        LocalDateTime fechaHora = LocalDateTime.now();
        canchaTest1 = new Cancha("nom1", "dir1", EnumTipoPartido.FUTBOL_5);
        jugadorTest = new Jugador("Lucho", EnumPosiciones.DELANTERO);
        jugadorTest1 = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        partidoPendiente = new Partido(1, fechaHora.plusHours(1), canchaTest1);
    }

    @Test
    void estadosPartidoCorrectamenteValidados() {
        LocalDateTime fechaHora = LocalDateTime.now();
        assertEquals(EnumEstadoPartido.PENDIENTE, partidoPendiente.getEstado());
        Partido partidoEnCurso1 = new Partido(2, fechaHora, canchaTest1);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso1.getEstado());
        Partido partidoEnCurso2 = new Partido(3, fechaHora.minusMinutes(30), canchaTest1);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso2.getEstado());
        Partido partidoFinalizado1 = new Partido(4, fechaHora.minusHours(1), canchaTest1);
        assertEquals(EnumEstadoPartido.FINALIZADO, partidoFinalizado1.getEstado());
        Partido partidoFinalizado2 = new Partido(5, fechaHora.minusHours(1).minusMinutes(30), canchaTest1);
        assertEquals(EnumEstadoPartido.FINALIZADO, partidoFinalizado2.getEstado());
    }

    @Test
    void noAgregaJugadorSiYaEstaEnAlgunEquipo() {
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest, true);
        assertThrows(NoAgregaJugadorException.class, () -> partidoPendiente.registrarJugadorEnEquipo(jugadorTest, false));
    }

    @Test
    void noRegistraVotoSiNoEstaFinalizadoElPartido() {
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest, true);
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest1, true);
        assertThrows(VotoInvalidoException.class, () -> partidoPendiente.registrarVoto(jugadorTest, jugadorTest1, 5));
    }

    @Test
    void noRegistraVotoSiNoEstanAmbosEnElPartido() {
        assertThrows(VotoInvalidoException.class, () -> partidoPendiente.registrarVoto(jugadorTest, jugadorTest1, 3));
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest, true);
        assertThrows(VotoInvalidoException.class, () -> partidoPendiente.registrarVoto(jugadorTest, jugadorTest1, 3));
        partidoPendiente.getEquipo1().eliminarJugador(jugadorTest);
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest1, false);
        assertThrows(VotoInvalidoException.class, () -> partidoPendiente.registrarVoto(jugadorTest1, jugadorTest, 3));
    }

    // TODO
    @Test
    void noRegistraVotoPasadasLas24Hs() {

    }

    // TODO
    @Test
    void noAdmiteVotosRepetidos() {

    }
}
