package dominio.clases;

import dominio.enums.EnumTipoPartidoCancha;
import excepciones.CanchaInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CanchaTest {

    @Test
    void valideoDeDatos() {
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("", "dir1", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("", "", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha(" ", "dir1", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", " ", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("no", "dir1", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "di", EnumTipoPartidoCancha.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "didididididididididididididididididididididididi", EnumTipoPartidoCancha.FUTBOL_5));
    }
}
