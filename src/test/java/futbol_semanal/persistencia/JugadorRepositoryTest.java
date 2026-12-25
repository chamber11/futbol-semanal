package futbol_semanal.persistencia;

import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.enums.EnumPosiciones;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class JugadorRepositoryTest {

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private EntityManager em;

    @Test
    void almacenamientoCorrectamente() {
        Jugador nuevoJugador = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        jugadorRepository.saveAndFlush(nuevoJugador);
        em.clear();
        Optional<Jugador> jugadorRetornado = jugadorRepository.findById("Chamber");
        assertFalse(jugadorRetornado.isEmpty());
        nuevoJugador = jugadorRetornado.get();
        assertEquals(5.0, nuevoJugador.getMedia(), 0.001);
        assertEquals("Chamber", nuevoJugador.getNickname());
        assertEquals(EnumPosiciones.DELANTERO, nuevoJugador.getPosPreferida());
    }

    @Test
    void verificacionNoExisteCorrectamente() {
        Optional<Jugador> jugadorInexistente = jugadorRepository.findById("Pedro");
        assertTrue(jugadorInexistente.isEmpty());
        assertFalse(jugadorRepository.existsById("Pedro"));
    }

    @Test
    void bdActualizaMismoId() {
        Jugador nuevoJugador = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        jugadorRepository.saveAndFlush(nuevoJugador);
        Jugador jugadorActualizado = new Jugador("Chamber", EnumPosiciones.DEFENSA);
        jugadorRepository.saveAndFlush(jugadorActualizado);
        em.clear();
        Jugador actualizado = jugadorRepository.findById("Chamber").get();
        assertEquals(EnumPosiciones.DEFENSA, actualizado.getPosPreferida());
    }

    @Test
    void bdNoAdmiteRepetidosMayusMinus() {
        Jugador nuevoJugador = new Jugador("Chamber", EnumPosiciones.DELANTERO);
        jugadorRepository.saveAndFlush(nuevoJugador);
        Jugador jugadorRepetido = new Jugador("ChaMBeR", EnumPosiciones.DEFENSA);
        assertThrows(DataIntegrityViolationException.class, () -> jugadorRepository.saveAndFlush(jugadorRepetido));
    }
}
