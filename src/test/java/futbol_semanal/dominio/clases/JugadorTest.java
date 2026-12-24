package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameInvalidoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void nicknameEnLosBordesEsValido() {
        assertDoesNotThrow(() -> new Jugador("abc", EnumPosiciones.DEFENSA));
        assertDoesNotThrow(() -> new Jugador("abcdefghijabcdefghij", EnumPosiciones.DEFENSA));
        assertThrows(NicknameInvalidoException.class, () -> new Jugador("abcdefghijabcdefghijk", EnumPosiciones.DEFENSA));
    }

    @Test
    void gettersDevuelvenLosDatosDelJugador() {
        Jugador jugadorTest = new Jugador("Chamber", EnumPosiciones.ARQUERO);
        assertEquals("Chamber", jugadorTest.getNickname());
        assertEquals(EnumPosiciones.ARQUERO, jugadorTest.getPosPreferida());
    }
}
