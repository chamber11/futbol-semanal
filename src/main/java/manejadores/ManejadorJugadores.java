package manejadores;

import dominio.clases.Jugador;
import dominio.enums.EnumPosiciones;
import excepciones.NicknameRepetidoException;

import java.util.HashMap;
import java.util.Map;

public class ManejadorJugadores {
    private static ManejadorJugadores instancia = null;
    private Map<String, Jugador> jugadores;

    private ManejadorJugadores() {
        jugadores = new HashMap<>();
    }

    private boolean existeUsuario(String nickname) {
        String lowerNickname = nickname.toLowerCase().strip();
        return jugadores.containsKey(lowerNickname);
    }

    public static ManejadorJugadores getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorJugadores();
        }
        return instancia;
    }

    public void altaUsuario(String nickname, EnumPosiciones posPreferida) throws NicknameRepetidoException {
        if (existeUsuario(nickname)) {
            throw new NicknameRepetidoException("El jugador ya existe en el sistema.");
        }
        else {
            Jugador nuevoJugador = new Jugador(nickname.strip(), posPreferida);
            this.jugadores.put(nickname.toLowerCase().strip(), nuevoJugador);
        }
    }

}
