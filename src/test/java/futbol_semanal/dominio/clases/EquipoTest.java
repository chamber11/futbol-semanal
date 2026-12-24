package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.clases.Cancha;
import futbol_semanal.dominio.clases.Equipo;
import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.clases.Partido;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.NoAgregaJugadorException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class EquipoTest {

    private Cancha canchaFut5;
    private Cancha canchaFut7;
    private Partido partidoFut5;
    private Partido partidoFut7;
    private Equipo equipo1Fut5;
    private Equipo equipo1Fut7;

    @BeforeEach
    void setUp() {
        canchaFut5 = new Cancha("nombreC1", "dirC1", EnumTipoPartido.FUTBOL_5);
        canchaFut7 = new Cancha("nombreC2", "dirC2", EnumTipoPartido.FUTBOL_7);
        partidoFut5 = new Partido(1, LocalDateTime.now().plusHours(1), canchaFut5);
        partidoFut7 = new Partido(2, LocalDateTime.now().plusHours(1), canchaFut7);
        equipo1Fut5 = partidoFut5.getEquipo1();
        equipo1Fut7 = partidoFut7.getEquipo1();

    }

    @Test
    void maximosPosiblesDeJugadoresEnEquipos() {
        Jugador jug1 = new Jugador("nick1", EnumPosiciones.DELANTERO);
        Jugador jug2 = new Jugador("nick2", EnumPosiciones.DELANTERO);
        Jugador jug3 = new Jugador("nick3", EnumPosiciones.DELANTERO);
        Jugador jug4 = new Jugador("nick4", EnumPosiciones.DELANTERO);
        Jugador jug5 = new Jugador("nick5", EnumPosiciones.DELANTERO);
        Jugador jug6 = new Jugador("nick6", EnumPosiciones.DELANTERO);
        Jugador jug7 = new Jugador("nick7", EnumPosiciones.DELANTERO);
        Jugador jug8 = new Jugador("nick8", EnumPosiciones.DELANTERO);
        equipo1Fut5.agregarJugador(jug1);
        equipo1Fut5.agregarJugador(jug2);
        equipo1Fut5.agregarJugador(jug3);
        equipo1Fut5.agregarJugador(jug4);
        equipo1Fut5.agregarJugador(jug5);
        equipo1Fut7.agregarJugador(jug1);
        equipo1Fut7.agregarJugador(jug2);
        equipo1Fut7.agregarJugador(jug3);
        equipo1Fut7.agregarJugador(jug4);
        equipo1Fut7.agregarJugador(jug5);
        equipo1Fut7.agregarJugador(jug6);
        equipo1Fut7.agregarJugador(jug7);
        assertThrows(NoAgregaJugadorException.class, () -> equipo1Fut5.agregarJugador(jug6));
        assertThrows(NoAgregaJugadorException.class, () -> equipo1Fut7.agregarJugador(jug8));
    }

    @Test
    void jugadorYaEnEquipo() {
        Jugador jug1 = new Jugador("nick1", EnumPosiciones.DELANTERO);
        equipo1Fut5.agregarJugador(jug1);
        assertThrows(NoAgregaJugadorException.class, () -> equipo1Fut5.agregarJugador(jug1));
    }

    @Test
    void noSeAgregaJugadorAPartidoEnCursoOFinalizado() {
        Jugador jug1 = new Jugador("nick1", EnumPosiciones.DELANTERO);
        Partido partidoFut5_1 = new Partido(1, LocalDateTime.now(), canchaFut5);
        Partido partidoFut5_2 = new Partido(1, LocalDateTime.now().minusHours(1), canchaFut5);
        Equipo equipo1Fut5_1 = partidoFut5_1.getEquipo1();
        Equipo equipo1Fut5_2 = partidoFut5_2.getEquipo1();
        assertThrows(NoAgregaJugadorException.class, () -> equipo1Fut5_1.agregarJugador(jug1));
        assertThrows(NoAgregaJugadorException.class, () -> equipo1Fut5_2.agregarJugador(jug1));
    }
}
