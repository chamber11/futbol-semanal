package futbol_semanal.manejadores;

import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameRepetidoException;
import futbol_semanal.manejadores.ManejadorJugadores;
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
    void creacionJugadorExitosa() {
            manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DELANTERO);
            assertNotNull(manejadorJugadores.getJugador("Chamber"));
    }

    @Test
    void jugadorRepetido() {
        manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DEFENSA);
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador("Chamber", EnumPosiciones.DEFENSA));
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador(" Chamber", EnumPosiciones.DELANTERO));
        assertThrows(NicknameRepetidoException.class, () -> manejadorJugadores.altaJugador("cHamBeR", EnumPosiciones.DELANTERO));
    }
}
