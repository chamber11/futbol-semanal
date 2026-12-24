package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.clases.Cancha;
import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.clases.Partido;
import futbol_semanal.dominio.enums.EnumEstadoPartido;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.NoAgregaJugadorException;
import futbol_semanal.excepciones.PartidoInvalidoException;
import futbol_semanal.excepciones.VotoInvalidoException;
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
    Jugador jugadorTest2;
    LocalDateTime ahora;

    @BeforeEach
    void setUp() {
        ahora = LocalDateTime.now();
        canchaTest1 = new Cancha("nom1", "dir1", EnumTipoPartido.FUTBOL_5);
        jugadorTest = new Jugador("Lucho", EnumPosiciones.DELANTERO);
        jugadorTest1 = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        jugadorTest2 = new Jugador("Pepe", EnumPosiciones.ARQUERO);
        partidoPendiente = new Partido(1, ahora.plusHours(1), canchaTest1);
        partidoFinalizado = new Partido(2, ahora.minusHours(1), canchaTest1);
    }

    @Test
    void estadosPartidoCorrectamenteValidados() {
        assertEquals(EnumEstadoPartido.PENDIENTE, partidoPendiente.getEstado());
        Partido partidoEnCurso1 = new Partido(2, ahora, canchaTest1);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso1.getEstado());
        Partido partidoEnCurso2 = new Partido(3, ahora.minusMinutes(30), canchaTest1);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso2.getEstado());
        Partido partidoFinalizado1 = new Partido(4, ahora.minusHours(1), canchaTest1);
        assertEquals(EnumEstadoPartido.FINALIZADO, partidoFinalizado1.getEstado());
        Partido partidoFinalizado2 = new Partido(5, ahora.minusHours(1).minusMinutes(30), canchaTest1);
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

    private void prepararVotacion() {
        partidoFinalizado.getEquipo1().agregarJugadorTESTONLY(jugadorTest);
        partidoFinalizado.getEquipo2().agregarJugadorTESTONLY(jugadorTest1);
        partidoFinalizado.getEquipo2().agregarJugadorTESTONLY(jugadorTest2);
        partidoFinalizado.registrarVoto(jugadorTest1, jugadorTest, 7);
        partidoFinalizado.registrarVoto(jugadorTest2, jugadorTest, 8);
    }

    // partidoFinalizado empezó en (ahora - 1h). La votación cierra 25 h después del inicio: ahora + 24h.
    private LocalDateTime despuesDelCierre() {
        return ahora.plusHours(24).plusMinutes(1);
    }

    @Test
    void actualizaLaMediaConElPromedioDeLosVotos() {
        prepararVotacion();
        assertTrue(partidoFinalizado.cerrarVotacion(despuesDelCierre()));
        // promedio = 7.5 -> 5 * 0.7 + 7.5 * 0.3 = 5.75
        assertEquals(5.75, jugadorTest.getMedia(), 0.0001);
        assertTrue(partidoFinalizado.isMediasActualizadas());
    }

    @Test
    void jugadorSinVotosNoCambiaSuMedia() {
        prepararVotacion();
        partidoFinalizado.cerrarVotacion(despuesDelCierre());
        assertEquals(5, jugadorTest1.getMedia(), 0.0001);
        assertEquals(5, jugadorTest2.getMedia(), 0.0001);
    }

    @Test
    void noCierraLaVotacionAntesDeTiempo() {
        prepararVotacion();
        assertFalse(partidoFinalizado.cerrarVotacion(ahora.plusHours(23)));
        assertEquals(5, jugadorTest.getMedia(), 0.0001);
        assertFalse(partidoFinalizado.isMediasActualizadas());
    }

    @Test
    void noAplicaLasMediasDosVeces() {
        prepararVotacion();
        assertTrue(partidoFinalizado.cerrarVotacion(despuesDelCierre()));
        assertFalse(partidoFinalizado.cerrarVotacion(despuesDelCierre().plusHours(1)));
        assertEquals(5.75, jugadorTest.getMedia(), 0.0001);
    }

    // ---------- Resultado ----------

    @Test
    void registraResultadoDePartidoFinalizado() {
        partidoFinalizado.registrarResultado(3, 2);
        assertEquals(3, partidoFinalizado.getGolesEquipo1());
        assertEquals(2, partidoFinalizado.getGolesEquipo2());
    }

    @Test
    void noRegistraResultadoSiElPartidoNoFinalizo() {
        PartidoInvalidoException e = assertThrows(PartidoInvalidoException.class,
                () -> partidoPendiente.registrarResultado(1, 0));
        assertEquals("Solo se puede cargar el resultado de un partido finalizado.", e.getMessage());
    }

    @Test
    void noRegistraGolesNegativos() {
        assertThrows(PartidoInvalidoException.class, () -> partidoFinalizado.registrarResultado(-1, 0));
        assertThrows(PartidoInvalidoException.class, () -> partidoFinalizado.registrarResultado(0, -1));
        assertDoesNotThrow(() -> partidoFinalizado.registrarResultado(0, 0));
    }
}
