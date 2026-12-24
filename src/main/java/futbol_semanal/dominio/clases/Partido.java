package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.enums.EnumEstadoPartido;
import futbol_semanal.excepciones.NoAgregaJugadorException;
import futbol_semanal.excepciones.PartidoInvalidoException;
import futbol_semanal.excepciones.VotoInvalidoException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Partido {
    private int id;
    private LocalDateTime fechaHora;
    private Cancha canchaAsociada;
    private boolean mediasActualizadas;
    private List<Voto> votosPartido;
    private Equipo equipo1;
    private Equipo equipo2;

    private boolean estaPartidoEnRangoHorarioParaVotar() {
        LocalDateTime inicio = fechaHora.plusHours(1);
        LocalDateTime fin = fechaHora.plusHours(25);
        LocalDateTime actual = LocalDateTime.now();
        return actual.isEqual(inicio) || (actual.isAfter(inicio) && actual.isBefore(fin));
    }

    private boolean sePuedeRegistrarVoto(Jugador votante, Jugador votado) {
        if (!this.getEstado().equals(EnumEstadoPartido.FINALIZADO)) {
            throw new VotoInvalidoException("El partido debe estar finalizado para empezar a votar");
        }
        if (!estaPartidoEnRangoHorarioParaVotar()) {
            throw new VotoInvalidoException("El tiempo para votar en este partido no empezó o ya terminó.");
        }
        if (!algunEquipoTieneAlJugador(votante) || !algunEquipoTieneAlJugador(votado)) {
            throw new VotoInvalidoException("Para votar, ambos jugadores deben haber jugado el partido.");
        }
        for (Voto voto : votosPartido) {
            if (voto.getJugadorVotante().equals(votante) && voto.getJugadorVotado().equals(votado)) {
                throw new VotoInvalidoException("Ya votaste a este jugador anteriormente.");
            }
        }
        return true;
    }

    public int getId() {
        return id;
    }

    public boolean isMediasActualizadas() {
        return mediasActualizadas;
    }

    private boolean algunEquipoTieneAlJugador(Jugador jugador) {
        return this.equipo1.tieneAlJugador(jugador) || this.equipo2.tieneAlJugador(jugador);
    }

    public boolean coincideHorario(LocalDateTime horarioPropuesto) {
        LocalDateTime inicioPartidoOriginal = this.fechaHora;
        LocalDateTime finPartidoOriginal = this.fechaHora.plusHours(1);
        LocalDateTime finPartidoPropuesto = horarioPropuesto.plusHours(1);
        return (!horarioPropuesto.isBefore(inicioPartidoOriginal) && horarioPropuesto.isBefore(finPartidoOriginal)) ||
                (finPartidoPropuesto.isAfter(inicioPartidoOriginal) && finPartidoPropuesto.isBefore(finPartidoOriginal));
    }

    Equipo getEquipo1() {
        return equipo1;
    }

    Equipo getEquipo2() {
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

    private double obtenerValorPromedioJugadorEnPartido(Jugador jugador, List<Voto> votos) {
        double res = 0;
        int cantVotos = 0;
        for (Voto voto : votos) {
            if (voto.getJugadorVotado().equals(jugador)) {
                res += voto.getValorVoto();
                ++cantVotos;
            }
        }
        return res / cantVotos;
    }

    private Set<Jugador> obtenerJugadoresVotados() {
        Set<Jugador> jugadoresVotados = new HashSet<>();
        for (Voto voto : votosPartido) {
            jugadoresVotados.add(voto.getJugadorVotado());
        }
        return jugadoresVotados;
    }

    private void actualizarMedias() {
        Set<Jugador> jugadoresVotados = obtenerJugadoresVotados();
        for (Jugador jugador : jugadoresVotados) {
            double prom = obtenerValorPromedioJugadorEnPartido(jugador, votosPartido);
            jugador.actualizarMedia(prom);
        }
    }

    // Recibe la hora actual como parámetro para poder testearlo (en producción se le pasa LocalDateTime.now()).
    boolean cerrarVotacion(LocalDateTime horaActual) {
        if (horaActual.isAfter(fechaHora.plusHours(25)) && !isMediasActualizadas()) {
            actualizarMedias();
            mediasActualizadas = true;
            return true;
        }
        return false;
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

    public void registrarVoto(Jugador votante, Jugador votado, int valorVoto) {
        if (sePuedeRegistrarVoto(votante, votado)) {
            Voto nuevoVoto = new Voto(votante, votado, this, valorVoto);
            votosPartido.add(nuevoVoto);
        }
    }

    public void registrarJugadorEnEquipo(Jugador jugador, boolean esEquipo1) {
        if (algunEquipoTieneAlJugador(jugador)) {
            throw new NoAgregaJugadorException("El jugador ya pertenece a alguno de los dos equipos");
        }
        if (esEquipo1) {
            this.equipo1.agregarJugador(jugador);
        }
        else {
            this.equipo2.agregarJugador(jugador);
        }
    }

    public void registrarResultado(int golesEquipo1, int golesEquipo2) {
        if (!this.getEstado().equals(EnumEstadoPartido.FINALIZADO)) {
            throw new PartidoInvalidoException("Solo se puede cargar el resultado de un partido finalizado.");
        }
        if (golesEquipo1 < 0 || golesEquipo2 < 0) {
            throw new PartidoInvalidoException("La cantidad de goles no puede ser negativa.");
        }
        this.equipo1.setCantGoles(golesEquipo1);
        this.equipo2.setCantGoles(golesEquipo2);
    }

    public int getGolesEquipo1() {
        return this.equipo1.getCantGoles();
    }

    public int getGolesEquipo2() {
        return this.equipo2.getCantGoles();
    }
}
