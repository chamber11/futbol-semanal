package dominio.clases;

import dominio.enums.EnumTipoPartido;
import excepciones.CanchaInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CanchaTest {

    @Test
    void valideoDeDatos() {
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("", "dir1", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("", "", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha(" ", "dir1", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", " ", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("no", "dir1", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "di", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "didididididididididididididididididididididididi", EnumTipoPartido.FUTBOL_5));
    }
}
