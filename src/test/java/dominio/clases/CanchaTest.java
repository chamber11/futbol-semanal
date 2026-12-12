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

    @Test
    void datosEnLosBordesSonValidos() {
        assertDoesNotThrow(() -> new Cancha("abc", "abc", EnumTipoPartido.FUTBOL_5));
        assertDoesNotThrow(() -> new Cancha("nom1", "abcdefghijabcdefghijabcdefghij", EnumTipoPartido.FUTBOL_5));
        assertThrows(CanchaInvalidaException.class, () -> new Cancha("nom1", "abcdefghijabcdefghijabcdefghijk", EnumTipoPartido.FUTBOL_5));
    }

    @Test
    void normalizaEspaciosAlCrear() {
        Cancha cancha = new Cancha("  nom1  ", " dir1 ", EnumTipoPartido.FUTBOL_5);
        assertEquals("nom1", cancha.getNombre());
        assertEquals("dir1", cancha.getDireccion());
    }
}
