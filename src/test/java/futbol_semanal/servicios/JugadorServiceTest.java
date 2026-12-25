package futbol_semanal.servicios;

import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameRepetidoException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class JugadorServiceTest {

    @Autowired
    private JugadorService jugadorService;

    @Test
    void creacionJugadorExitosa() {
        jugadorService.altaJugador("Chamber", EnumPosiciones.DELANTERO);
        Jugador jugador = jugadorService.getJugador("Chamber");
        assertEquals("Chamber", jugador.getNickname());
        assertEquals(EnumPosiciones.DELANTERO, jugador.getPosPreferida());
        assertEquals(5.0, jugador.getMedia(), 0.001);
    }

    @Test
    void jugadorRepetido() {
        jugadorService.altaJugador("Chamber", EnumPosiciones.DEFENSA);
        assertThrows(NicknameRepetidoException.class, () -> jugadorService.altaJugador("Chamber", EnumPosiciones.DEFENSA));
        assertThrows(NicknameRepetidoException.class, () -> jugadorService.altaJugador(" Chamber", EnumPosiciones.DELANTERO));
        assertThrows(NicknameRepetidoException.class, () -> jugadorService.altaJugador("cHamBeR", EnumPosiciones.DELANTERO));
    }

    @Test
    void existeJugadorIgnoraMayusculasYEspacios() {
        assertFalse(jugadorService.existeJugador("Chamber"));
        jugadorService.altaJugador("Chamber", EnumPosiciones.DELANTERO);
        assertTrue(jugadorService.existeJugador("Chamber"));
        assertTrue(jugadorService.existeJugador("  cHAMBER  "));
    }
}
