package dominio.clases;

import dominio.enums.EnumTipoPartido;
import dominio.enums.EnumEstadoPartido;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Partido {
    private int id;
    private LocalDateTime fechaHora;
    private String nombreCancha;
    private String dirCancha;
    private EnumTipoPartido tipo;
    private boolean mediasActualizadas;
    private List<Voto> votosPartido;
    private Equipo equipo1;
    private Equipo equipo2;

    public Partido(int id, LocalDateTime fechaHora, String nombreCancha,
                   String dirCancha, EnumTipoPartido tipo) {
    }

    public int getId() {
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
