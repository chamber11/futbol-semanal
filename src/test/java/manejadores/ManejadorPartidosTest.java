package manejadores;

import dominio.clases.Cancha;
import dominio.enums.EnumTipoPartidoCancha;
import excepciones.PartidoInvalidoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorPartidosTest {

    private ManejadorPartidos manejadorPartidos;

    @BeforeEach
    void resetManejador() {
        manejadorPartidos = ManejadorPartidos.resetManejador();
    }

    @Test
    void creacionPartidoExitosa() {
        Cancha canchaTest = new Cancha("canchaTest1", "dirTest1", EnumTipoPartidoCancha.FUTBOL_5);
        manejadorPartidos.altaPartido(LocalDateTime.now(), canchaTest, EnumTipoPartidoCancha.FUTBOL_5);
        manejadorPartidos.altaPartido(LocalDateTime.now().plusHours(1), canchaTest, EnumTipoPartidoCancha.FUTBOL_5);
        assertNotNull(manejadorPartidos.getPartido(0));
        assertNotNull(manejadorPartidos.getPartido(1));
    }

    @Test
    void partidosCoincidentesEnMismaCancha() {
        Cancha canchaTest = new Cancha("canchaTest1", "dirTest1", EnumTipoPartidoCancha.FUTBOL_5);
        LocalDateTime fechaHora = LocalDateTime.now();
        manejadorPartidos.altaPartido(fechaHora, canchaTest, EnumTipoPartidoCancha.FUTBOL_5);
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora.plusMinutes(59), canchaTest, EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora.plusMinutes(30), canchaTest, EnumTipoPartidoCancha.FUTBOL_5));
    }
}
