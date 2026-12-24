package futbol_semanal.manejadores;

import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.PartidoInvalidoException;
import futbol_semanal.manejadores.ManejadorCanchas;
import futbol_semanal.manejadores.ManejadorPartidos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorPartidosTest {

    private ManejadorPartidos manejadorPartidos;
    private LocalDateTime fechaHora;

    @BeforeEach
    void resetManejador() {
        manejadorPartidos = ManejadorPartidos.resetManejador();
        ManejadorCanchas manejadorCanchas = ManejadorCanchas.resetManejador();
        manejadorCanchas.altaCancha("canchaTest1", "dirTest1", EnumTipoPartido.FUTBOL_5);
        manejadorCanchas.altaCancha("canchaTest2", "dirTest2", EnumTipoPartido.FUTBOL_7);
        fechaHora = LocalDateTime.now().plusDays(1);
    }

    @Test
    void creacionPartidoExitosa() {
        manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1");
        manejadorPartidos.altaPartido(fechaHora.plusHours(1), "canchaTest1", "dirTest1");
        assertNotNull(manejadorPartidos.getPartido(1));
        assertNotNull(manejadorPartidos.getPartido(2));
    }

    @Test
    void elPartidoUsaLaCanchaRegistrada() {
        manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1");
        assertSame(ManejadorCanchas.getInstancia().getCancha("canchaTest1", "dirTest1"),
                manejadorPartidos.getPartido(1).getCancha());
    }

    @Test
    void noCreaPartidoEnCanchaNoRegistrada() {
        PartidoInvalidoException e = assertThrows(PartidoInvalidoException.class,
                () -> manejadorPartidos.altaPartido(fechaHora, "canchaInexistente", "dirTest1"));
        assertEquals("La cancha no está registrada en el sistema.", e.getMessage());
    }

    @Test
    void partidosCoincidentesEnMismaCancha() {
        manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1");
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1"));
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora.plusMinutes(30), "canchaTest1", "dirTest1"));
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora.plusMinutes(59), "canchaTest1", "dirTest1"));
        assertThrows(PartidoInvalidoException.class, () -> manejadorPartidos.altaPartido(fechaHora.minusMinutes(30), "canchaTest1", "dirTest1"));
    }

    @Test
    void partidosQueSeTocanPeroNoSePisanSePermiten() {
        manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1");
        assertDoesNotThrow(() -> manejadorPartidos.altaPartido(fechaHora.plusHours(1), "canchaTest1", "dirTest1"));
        assertDoesNotThrow(() -> manejadorPartidos.altaPartido(fechaHora.minusHours(1), "canchaTest1", "dirTest1"));
    }

    @Test
    void mismaHoraEnOtraCanchaSePermite() {
        manejadorPartidos.altaPartido(fechaHora, "canchaTest1", "dirTest1");
        assertDoesNotThrow(() -> manejadorPartidos.altaPartido(fechaHora, "canchaTest2", "dirTest2"));
    }
}
