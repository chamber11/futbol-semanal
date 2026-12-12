package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumTipoPartido;
import excepciones.NoAgregaJugadorException;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private int cantGoles;
    private List<Jugador> jugadores;
    private Partido partidoAsociado;

    public Equipo(Partido partidoAsociado) {
        this.cantGoles = 0;
        this.jugadores = new ArrayList<Jugador>();
        this.partidoAsociado = partidoAsociado;
    }

    void agregarJugadorTESTONLY(Jugador j) {
        jugadores.add(j);
    }

    public boolean tieneAlJugador(Jugador jugador) {
        return jugadores.contains(jugador);
    }

    private boolean esPosibleAgregarJugador(Jugador jugador) {
        EnumTipoPartido tipoPartido = partidoAsociado.getCancha().getTipo();
        boolean estaPendientePartido = partidoAsociado.getEstado().equals(EnumEstadoPartido.PENDIENTE);
        if (!estaPendientePartido) {
            throw new NoAgregaJugadorException("El partido no se encuentra pendiente.");
        }

        if (tieneAlJugador(jugador)) {
            throw new NoAgregaJugadorException("Ya estás anotado en este equipo.");
        }

        if (tipoPartido.equals(EnumTipoPartido.FUTBOL_5) && jugadores.size() == 5) {
            throw new NoAgregaJugadorException("No quedan cupos para este equipo.");
        }

        if (tipoPartido.equals(EnumTipoPartido.FUTBOL_7) && jugadores.size() == 7) {
            throw new NoAgregaJugadorException("No quedan cupos para este equipo.");
        }

        return true;
    }

    public void eliminarJugador(Jugador jugador) {
        jugadores.remove(jugador);
    }

    public void agregarJugador(Jugador nuevoJugador) {
        if (esPosibleAgregarJugador(nuevoJugador)) {
            jugadores.add(nuevoJugador);
        }
    }
}
