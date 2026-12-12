package dominio.clases;

import dominio.enums.EnumEstadoPartido;
import dominio.enums.EnumTipoPartidoCancha;
import excepciones.PartidoInvalidoException;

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

    public boolean coincideHorario(LocalDateTime horarioPropuesto) {
        return this.fechaHora.isEqual(horarioPropuesto) || horarioPropuesto.isBefore(this.fechaHora.plusHours(1));
    }

    public Partido(int id, LocalDateTime fechaHora, Cancha cancha, EnumTipoPartidoCancha tipo) {
        if (!cancha.getTipo().equals(tipo)) {
            throw new PartidoInvalidoException("El tipo de partido no es admitido por la cancha.");
        }
        this.id = id;
        this.fechaHora = fechaHora;
        this.canchaAsociada = cancha;
        this.mediasActualizadas = false;
        this.votosPartido = new ArrayList<>();
        this.equipo1 = new Equipo(this);
        this.equipo2 = new Equipo(this);
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public Cancha getCancha() {
        return this.canchaAsociada;
    }

    public boolean estanActualizadasLasMedias() {
        return mediasActualizadas;
    }

    public List<Voto> getVotosPartido() {
        return List.copyOf(this.votosPartido);
    }

    public Equipo getEquipo1() {
        return equipo1;
    }

    public Equipo getEquipo2() {
        return equipo2;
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
}
