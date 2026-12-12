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
    Partido partidoFinalizado;
    Jugador jugadorTest;
    Jugador jugadorTest1;

    @BeforeEach
    void setUp() {
        LocalDateTime fechaHora = LocalDateTime.now();
        canchaTest1 = new Cancha("nom1", "dir1", EnumTipoPartido.FUTBOL_5);
        jugadorTest = new Jugador("Lucho", EnumPosiciones.DELANTERO);
        jugadorTest1 = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        partidoPendiente = new Partido(1, fechaHora.plusHours(1), canchaTest1);
        partidoFinalizado = new Partido(2, fechaHora.minusHours(1), canchaTest1);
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
        assertThrows(VotoInvalidoException.class, () -> partidoFinalizado.registrarVoto(jugadorTest, jugadorTest1, 3));
        partidoFinalizado.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        assertThrows(VotoInvalidoException.class, () -> partidoFinalizado.registrarVoto(jugadorTest, jugadorTest1, 3));
        partidoFinalizado.getEquipo1().eliminarJugador(jugadorTest);
        partidoFinalizado.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        assertThrows(VotoInvalidoException.class, () -> partidoFinalizado.registrarVoto(jugadorTest1, jugadorTest, 3));
    }

    @Test
    void noRegistraVotoFueraDeHorario() {
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest, true);
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest1, false);
        assertThrows(VotoInvalidoException.class, () -> partidoPendiente.registrarVoto(jugadorTest, jugadorTest1, 1));
        Partido partidoEnCurso = new Partido(5, LocalDateTime.now().minusMinutes(59), canchaTest1);
        partidoEnCurso.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        partidoEnCurso.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        assertThrows(VotoInvalidoException.class, () -> partidoEnCurso.registrarVoto(jugadorTest, jugadorTest1, 1));
    }

    // TODO
    @Test
    void noAdmiteVotosRepetidos() {
        partidoFinalizado.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        partidoFinalizado.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        partidoFinalizado.registrarVoto(jugadorTest, jugadorTest1, 1);
        assertThrows(VotoInvalidoException.class, () -> partidoFinalizado.registrarVoto(jugadorTest, jugadorTest1, 1));
    }

    @Test
    void noRegistraVotoDespuesDeLas24Horas() {
        Partido partidoViejo = new Partido(6, LocalDateTime.now().minusHours(26), canchaTest1);
        partidoViejo.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        partidoViejo.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        VotoInvalidoException e = assertThrows(VotoInvalidoException.class,
                () -> partidoViejo.registrarVoto(jugadorTest, jugadorTest1, 7));
        assertEquals("El tiempo para votar en este partido no empezó o ya terminó.", e.getMessage());
    }

    @Test
    void registraVotoValidoDentroDeLaVentana() {
        partidoFinalizado.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        partidoFinalizado.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        assertDoesNotThrow(() -> partidoFinalizado.registrarVoto(jugadorTest, jugadorTest1, 7));
        assertDoesNotThrow(() -> partidoFinalizado.registrarVoto(jugadorTest1, jugadorTest, 8));
    }

    @Test
    void noAgregaJugadorSiYaEstaEnElOtroEquipo() {
        partidoPendiente.registrarJugadorEnEquipo(jugadorTest, false);
        assertThrows(NoAgregaJugadorException.class, () -> partidoPendiente.registrarJugadorEnEquipo(jugadorTest, true));
    }
}
