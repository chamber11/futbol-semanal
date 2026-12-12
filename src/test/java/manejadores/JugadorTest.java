package manejadores;

import dominio.clases.Jugador;
import dominio.enums.EnumPosiciones;
import excepciones.NicknameInvalidoException;
import excepciones.NicknameRepetidoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class JugadorTest {

    @Test
    void jugadorNombreMuyLargo() {
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("chamberrrrchamberrrrchamberrrrchamberrrrchamberrrrchamberrrr", EnumPosiciones.DELANTERO));
    }

    @Test
    void jugadorConCaracteresInvalidos() {
        assertThrows(NicknameInvalidoException.class, () -> new Jugador(" ch AMBER", EnumPosiciones.DEFENSA));
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("  c", EnumPosiciones.DEFENSA));
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("   ", EnumPosiciones.DEFENSA));
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("c", EnumPosiciones.DEFENSA));
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("ch", EnumPosiciones.DEFENSA));
    }

    @Test
    void mediaInicializadaCorrectamente() {
        Jugador jugadorTest = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        assertEquals(5, jugadorTest.getMedia());
    }
}
