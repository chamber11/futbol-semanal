package futbol_semanal.servicios;

import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameRepetidoException;
import futbol_semanal.excepciones.NoExisteJugadorException;
import futbol_semanal.persistencia.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class JugadorService {
    private final JugadorRepository jugadores;

    public JugadorService(JugadorRepository jugadores) {
        this.jugadores = jugadores;
    }

    private String quitarEspaciosNick(String nickname) {
        return nickname.strip();
    }

    public boolean existeJugador(String nickname) {
        String nickNormalizado = quitarEspaciosNick(nickname);
        return jugadores.existsByNicknameIgnoreCase(nickNormalizado);
    }

    public Jugador getJugador(String nickname) {
        String nickNormalizado = quitarEspaciosNick(nickname);
        Optional<Jugador> jugadorBuscado = jugadores.findByNicknameIgnoreCase(nickNormalizado);
        return jugadorBuscado.orElseThrow(() -> new NoExisteJugadorException("El jugador indicado no existe."));
    }

    @Transactional
    public void altaJugador(String nickname, EnumPosiciones posicion) {
        String nickNormalizado = quitarEspaciosNick(nickname);
        if (existeJugador(nickNormalizado)) {
            throw new NicknameRepetidoException("El jugador ya existe en el sistema.");
        }
        Jugador nuevoJugador = new Jugador(nickNormalizado, posicion);
        jugadores.save(nuevoJugador);
    }
}
