package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.enums.EnumEstadoPartido;
import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.NoAgregaJugadorException;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private int cantGoles;
    private List<Jugador> jugadores;
    private Partido partidoAsociado;

    Equipo(Partido partidoAsociado) {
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

    void setCantGoles(int cantGoles) {
        this.cantGoles = cantGoles;
    }

    int getCantGoles() {
        return cantGoles;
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

    void eliminarJugador(Jugador jugador) {
        jugadores.remove(jugador);
    }

    void agregarJugador(Jugador nuevoJugador) {
        if (esPosibleAgregarJugador(nuevoJugador)) {
            jugadores.add(nuevoJugador);
        }
    }
}
