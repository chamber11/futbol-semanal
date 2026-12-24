package futbol_semanal.manejadores;

import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.CanchaRepetidaException;
import futbol_semanal.manejadores.ManejadorCanchas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorCanchasTest {

    private ManejadorCanchas manejadorCanchas;

    @BeforeEach
    void resetManejador() {
        manejadorCanchas = ManejadorCanchas.resetManejador();
    }

    @Test
    void noHayCanchasRepetidas() {
        manejadorCanchas.altaCancha("nom1", "dir1", EnumTipoPartido.FUTBOL_5);
        assertThrows(CanchaRepetidaException.class, () -> manejadorCanchas.altaCancha("nom1", "dir1", EnumTipoPartido.FUTBOL_7));
        assertThrows(CanchaRepetidaException.class, () -> manejadorCanchas.altaCancha(" nom1 ", "dir1", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaRepetidaException.class, () -> manejadorCanchas.altaCancha("NOM1", "DIR1", EnumTipoPartido.FUTBOL_5));
    }

    @Test
    void mismoNombreEnOtraDireccionSePermite() {
        manejadorCanchas.altaCancha("nom1", "dir1", EnumTipoPartido.FUTBOL_5);
        assertDoesNotThrow(() -> manejadorCanchas.altaCancha("nom1", "dir2", EnumTipoPartido.FUTBOL_5));
    }

    @Test
    void getCanchaDevuelveLaRegistrada() {
        manejadorCanchas.altaCancha("nom1", "dir1", EnumTipoPartido.FUTBOL_7);
        assertNotNull(manejadorCanchas.getCancha("nom1", "dir1"));
        assertEquals(EnumTipoPartido.FUTBOL_7, manejadorCanchas.getCancha("nom1", "dir1").getTipo());
    }

    @Test
    void getCanchaInexistenteDevuelveNull() {
        assertNull(manejadorCanchas.getCancha("noExiste", "dir1"));
    }
}
