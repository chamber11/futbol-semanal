package dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Partido {
    private String id;
    private LocalDateTime fechaHora;
    private String nombreCancha;
    private String dirCancha;
    private EnumTipoPartido tipo;
    private boolean mediasActualizadas;
    private List<Voto> votosPartido;
    private Equipo equipo1;
    private Equipo equipo2;

    Partido(String id, LocalDateTime fechaHora, String nombreCancha,
                   String dirCancha, EnumTipoPartido tipo) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.nombreCancha = nombreCancha;
        this.dirCancha = dirCancha;
        this.tipo = tipo;
        this.mediasActualizadas = false;
        this.votosPartido = new ArrayList<Voto>();
        this.equipo1 = new Equipo(this);
        this.equipo2 = new Equipo(this);
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getNombreCancha() {
        return nombreCancha;
    }

    public String getDirCancha() {
        return dirCancha;
    }

    public EnumTipoPartido getTipo() {
        return tipo;
    }

    public boolean isMediasActualizadas() {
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

    public enumEstadoPartido getEstado() {
        LocalDateTime fechaHoraFinal = this.fechaHora.plusHours(1);
        LocalDateTime fechaHoraInicial = this.fechaHora;
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        if (fechaHoraActual.isBefore(fechaHoraInicial)) {
            return enumEstadoPartido.PENDIENTE;
        }
        else if (fechaHoraActual.isBefore(fechaHoraFinal)) {
            return enumEstadoPartido.EN_CURSO;
        }
        else {
            return enumEstadoPartido.FINALIZADO;
        }
    }
}
