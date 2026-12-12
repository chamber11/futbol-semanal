package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumTipoPartidoCancha;
import excepciones.PartidoInvalidoException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class PartidoTest {

    @Test
    void partidoFut5EnCancha7YViceversa() {
        Cancha canchaTest1 = new Cancha("canchaTest1", "dirTest1", EnumTipoPartidoCancha.FUTBOL_5);
        Cancha canchaTest2 = new Cancha("canchaTest2", "dirTest2", EnumTipoPartidoCancha.FUTBOL_7);
        LocalDateTime fechaHora = LocalDateTime.now();
        assertThrows(PartidoInvalidoException.class, () -> new Partido(1, fechaHora, canchaTest1, EnumTipoPartidoCancha.FUTBOL_7));
        assertThrows(PartidoInvalidoException.class, () -> new Partido(2, fechaHora, canchaTest2, EnumTipoPartidoCancha.FUTBOL_5));
    }

    @Test
    void estadosPartidoCorrectamenteValidados() {
        Cancha canchaTest1 = new Cancha("canchaTest1", "dirTest1", EnumTipoPartidoCancha.FUTBOL_5);
        LocalDateTime fechaHora = LocalDateTime.now();
        Partido partidoPendiente = new Partido(1, fechaHora.plusHours(1), canchaTest1, EnumTipoPartidoCancha.FUTBOL_5);
        assertEquals(EnumEstadoPartido.PENDIENTE, partidoPendiente.getEstado());
        Partido partidoEnCurso1 = new Partido(2, fechaHora, canchaTest1, EnumTipoPartidoCancha.FUTBOL_5);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso1.getEstado());
        Partido partidoEnCurso2 = new Partido(3, fechaHora.minusMinutes(30), canchaTest1, EnumTipoPartidoCancha.FUTBOL_5);
        assertEquals(EnumEstadoPartido.EN_CURSO, partidoEnCurso2.getEstado());
        Partido partidoFinalizado1 = new Partido(4, fechaHora.minusHours(1), canchaTest1, EnumTipoPartidoCancha.FUTBOL_5);
        assertEquals(EnumEstadoPartido.FINALIZADO, partidoFinalizado1.getEstado());
        Partido partidoFinalizado2 = new Partido(5, fechaHora.minusHours(1).minusMinutes(30), canchaTest1, EnumTipoPartidoCancha.FUTBOL_5);
        assertEquals(EnumEstadoPartido.FINALIZADO, partidoFinalizado2.getEstado());
    }
}
