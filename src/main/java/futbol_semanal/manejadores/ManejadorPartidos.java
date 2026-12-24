package futbol_semanal.manejadores;

import futbol_semanal.dominio.clases.Cancha;
import futbol_semanal.dominio.clases.Partido;
import futbol_semanal.excepciones.PartidoInvalidoException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ManejadorPartidos {
    private static ManejadorPartidos instancia = null;
    private static int ultimoPartidoId = 1;
    private Map<Integer, Partido> partidos;
    private ManejadorPartidos() {
        partidos = new HashMap<>();
    }

    private boolean existePartidoCoincidente(LocalDateTime fechaHora, Cancha cancha) {
        for (Partido partido : partidos.values()) {
            if (partido.getCancha().equals(cancha) && partido.coincideHorario(fechaHora)) {
                return true;
            }
        }
        return false;
    }

    // SOLO PARA TESTING.
    static ManejadorPartidos resetManejador() {
        instancia = null;
        ultimoPartidoId = 1;
        return getInstancia();
    }

    public static ManejadorPartidos getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorPartidos();
        }
        return instancia;
    }

    public Partido getPartido(int id) {
        return partidos.get(id);
    }

    public void altaPartido(LocalDateTime fechaHora, String nombreCancha, String dirCancha) {
        Cancha cancha = ManejadorCanchas.getInstancia().getCancha(nombreCancha, dirCancha);
        if (cancha == null) {
            throw new PartidoInvalidoException("La cancha no está registrada en el sistema.");
        }
        if (existePartidoCoincidente(fechaHora, cancha)) {
            throw new PartidoInvalidoException("Ya hay un partido en esa cancha y ese horario");
        }
        Partido nuevoPartido = new Partido(ultimoPartidoId, fechaHora, cancha);
        partidos.put(ultimoPartidoId, nuevoPartido);
        ++ultimoPartidoId;
    }
}
