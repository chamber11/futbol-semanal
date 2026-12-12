package manejadores;

import dominio.enums.EnumTipoPartido;
import excepciones.CanchaRepetidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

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
    }
}
