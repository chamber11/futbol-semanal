package futbol_semanal.manejadores;

import futbol_semanal.dominio.clases.Jugador;
import futbol_semanal.dominio.enums.EnumPosiciones;
import futbol_semanal.excepciones.NicknameRepetidoException;

import java.util.HashMap;
import java.util.Map;

public class ManejadorJugadores {
    private static ManejadorJugadores instancia = null;
    private Map<String, Jugador> jugadores;

    private ManejadorJugadores() {
        jugadores = new HashMap<>();
    }

    // SOLO PARA TESTING.
    static ManejadorJugadores resetManejador() {
        instancia = null;
        return getInstancia();
    }

    private String normalizarNick(String nickname) {
        return nickname.toLowerCase().strip();
    }

    private boolean existeJugador(String nickname) {
        return jugadores.containsKey(normalizarNick(nickname));
    }

    public static ManejadorJugadores getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorJugadores();
        }
        return instancia;
    }

    public Jugador getJugador(String nickname) {
        return jugadores.get(normalizarNick(nickname));
    }

    public void altaJugador(String nickname, EnumPosiciones posPreferida) {
        if (existeJugador(nickname)) {
            throw new NicknameRepetidoException("El jugador ya existe en el sistema.");
        }
        else {
            Jugador nuevoJugador = new Jugador(nickname.strip(), posPreferida);
            this.jugadores.put(nickname.toLowerCase().strip(), nuevoJugador);
        }
    }

}
