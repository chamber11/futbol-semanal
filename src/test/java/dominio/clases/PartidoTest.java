package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumPosiciones;
import dominio.enums.EnumTipoPartido;
import excepciones.NoAgregaJugadorException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class PartidoTest {

    @Test
    void estadosPartidoCorrectamenteValidados() {
        Cancha canchaTest1 = new Cancha("canchaTest1", "dirTest1", EnumTipoPartido.FUTBOL_5);
        LocalDateTime fechaHora = LocalDateTime.now();
        Partido partidoPendiente = new Partido(1, fechaHora.plusHours(1), canchaTest1);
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
        Cancha canchaTest1 = new Cancha("canchaTest1", "dirTest1", EnumTipoPartido.FUTBOL_5);
        LocalDateTime fechaHora = LocalDateTime.now();
        Partido partidoTest = new Partido(1, fechaHora.plusHours(1), canchaTest1);
        Jugador jugadorTest = new Jugador("Lucho", EnumPosiciones.DELANTERO);
        partidoTest.registrarJugadorEnEquipo(jugadorTest, true);
        assertThrows(NoAgregaJugadorException.class, () -> partidoTest.registrarJugadorEnEquipo(jugadorTest, false));
    }
}
