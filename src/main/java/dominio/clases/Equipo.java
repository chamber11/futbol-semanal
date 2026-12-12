package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumTipoPartidoCancha;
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

    private boolean esPosibleAgregarJugador(Jugador jugador) {
        EnumTipoPartidoCancha tipoPartido = partidoAsociado.getCancha().getTipo();
        boolean estaPendientePartido = partidoAsociado.getEstado().equals(EnumEstadoPartido.PENDIENTE);
        if (!estaPendientePartido) {
            throw new NoAgregaJugadorException("El partido no se encuentra pendiente.");
        }

        if (jugadores.contains(jugador)) {
            throw new NoAgregaJugadorException("Ya estás anotado en este equipo.");
        }

        if (tipoPartido.equals(EnumTipoPartidoCancha.FUTBOL_5) && jugadores.size() == 5) {
            throw new NoAgregaJugadorException("No quedan cupos para este equipo.");
        }

        if (tipoPartido.equals(EnumTipoPartidoCancha.FUTBOL_7) && jugadores.size() == 7) {
            throw new NoAgregaJugadorException("No quedan cupos para este equipo.");
        }

        return true;
    }

    public void agregarJugador(Jugador nuevoJugador) {
        if (esPosibleAgregarJugador(nuevoJugador)) {
            jugadores.add(nuevoJugador);
        }
    }
}
