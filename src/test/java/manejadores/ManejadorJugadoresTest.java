package manejadores;

import dominio.enums.EnumPosiciones;
import excepciones.NicknameInvalidoException;
import excepciones.NicknameRepetidoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorJugadoresTest {

    private ManejadorJugadores manejadorJugadores;

    @BeforeEach
    void resetManejador() {
        manejadorJugadores = ManejadorJugadores.resetManejador();
    }

    @Test
    void creacionJugadorExitosa() throws NicknameRepetidoException {
            manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DELANTERO);
            assertNotNull(manejadorJugadores.getJugador("Chamber"));
    }

    @Test
    void mediaInicializadaCorrectamente() throws NicknameRepetidoException, NicknameInvalidoException {
        manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DELANTERO);
        assertEquals(5, manejadorJugadores.getJugador("Chamber").getMedia());
    }

    @Test
    void jugadorRepetido() throws NicknameRepetidoException, NicknameInvalidoException {
        manejadorJugadores.altaJugador("Blasko", EnumPosiciones.DEFENSA);
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador("Blasko", EnumPosiciones.DEFENSA));
    }

    @Test
    void jugadorConEspaciosNombre() throws NicknameRepetidoException, NicknameInvalidoException {
        manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DELANTERO);
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador(" Chamber", EnumPosiciones.DELANTERO));
    }

    @Test
    void jugadorConMayusOMinus() throws NicknameRepetidoException, NicknameInvalidoException {
        manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DELANTERO);
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador("cHamBeR", EnumPosiciones.DELANTERO));
    }

    @Test
    void jugadorConCaracteresInvalidos() throws NicknameRepetidoException, NicknameInvalidoException {
        assertThrows(NicknameInvalidoException.class, () -> manejadorJugadores.altaJugador("_", EnumPosiciones.MEDIOCAMPO));
        assertThrows(NicknameInvalidoException.class, () -> manejadorJugadores.altaJugador(" ch AMBER", EnumPosiciones.DEFENSA));
    }
}
