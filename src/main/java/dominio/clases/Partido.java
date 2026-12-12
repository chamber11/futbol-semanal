package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import excepciones.NoAgregaJugadorException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Partido {
    private int id;
    private LocalDateTime fechaHora;
    private Cancha canchaAsociada;
    private boolean mediasActualizadas;
    private List<Voto> votosPartido;
    private Equipo equipo1;
    private Equipo equipo2;

    // TODO
    private boolean sePuedeRegistrarVoto(Jugador votante) {
        return false;
    }

    private boolean estaEnAlgunoDeLosDosEquipos(Jugador jugador) {
        return this.equipo1.tieneAlJugador(jugador) || this.equipo2.tieneAlJugador(jugador);
    }

    public boolean coincideHorario(LocalDateTime horarioPropuesto) {
        return this.fechaHora.isEqual(horarioPropuesto) || horarioPropuesto.isBefore(this.fechaHora.plusHours(1));
    }

    public Equipo getEquipo1() {
        return equipo1;
    }

    public Equipo getEquipo2() {
        return equipo2;
    }

    public Partido(int id, LocalDateTime fechaHora, Cancha cancha) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.canchaAsociada = cancha;
        this.mediasActualizadas = false;
        this.votosPartido = new ArrayList<>();
        this.equipo1 = new Equipo(this);
        this.equipo2 = new Equipo(this);
    }

    public Cancha getCancha() {
        return this.canchaAsociada;
    }

    public boolean estanActualizadasLasMedias() {
        return mediasActualizadas;
    }

    public EnumEstadoPartido getEstado() {
        LocalDateTime fechaHoraFinal = this.fechaHora.plusHours(1);
        LocalDateTime fechaHoraInicial = this.fechaHora;
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        if (fechaHoraActual.isBefore(fechaHoraInicial)) {
            return EnumEstadoPartido.PENDIENTE;
        }
        else if (fechaHoraActual.isBefore(fechaHoraFinal)) {
            return EnumEstadoPartido.EN_CURSO;
        }
        else {
            return EnumEstadoPartido.FINALIZADO;
        }
    }

    // TODO
    public void registrarVoto(Jugador votante, Jugador votado, int valorVoto) {
    }

    public void registrarJugadorEnEquipo(Jugador jugador, boolean esEquipo1) {
        if (estaEnAlgunoDeLosDosEquipos(jugador)) {
            throw new NoAgregaJugadorException("El jugador ya pertenece a alguno de los dos equipos");
        }
        if (esEquipo1) {
            this.equipo1.agregarJugador(jugador);
        }
        else {
            this.equipo2.agregarJugador(jugador);
        }
    }
}
