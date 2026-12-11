package manejadores;

import dominio.clases.Jugador;
import dominio.enums.EnumPosiciones;
import excepciones.NicknameCortoException;
import excepciones.NicknameInvalidoException;
import excepciones.NicknameRepetidoException;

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

    private boolean existeJugador(String nickname) {
        String lowerNickname = nickname.toLowerCase().strip();
        return jugadores.containsKey(lowerNickname);
    }

    private boolean nombreValido(String nickname) {
        String lowerNickname = nickname.toLowerCase();
        if (lowerNickname.matches("[a-zA-Z0-9]{3,20}")) {
            return true;
        }
        return false;
    }

    public Jugador getJugador(String nickname) {
        String lowerNickname = nickname.toLowerCase().strip();
        return jugadores.get(lowerNickname);
    }

    public static ManejadorJugadores getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorJugadores();
        }
        return instancia;
    }

    public void altaJugador(String nickname, EnumPosiciones posPreferida) {
        if (existeJugador(nickname)) {
            throw new NicknameRepetidoException("El jugador ya existe en el sistema.");
        }
        else if (nickname.length() < 3) {
            throw new NicknameCortoException("El nickname tiene que tener tres caracteres.");
        }
        else if (!nombreValido(nickname)) {
            throw new NicknameInvalidoException("El nickname tiene caracteres inválidos.");
        }
        else {
            Jugador nuevoJugador = new Jugador(nickname.strip(), posPreferida);
            this.jugadores.put(nickname.toLowerCase().strip(), nuevoJugador);
        }
    }

}
