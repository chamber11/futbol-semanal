package dominio.clases;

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
}
