package manejadores;

import dominio.clases.Partido;
import dominio.enums.EnumTipoPartido;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ManejadorPartidos {
    private static ManejadorPartidos instancia = null;
    private static int ultimoPartidoId = 0;
    private Map<Integer, Partido> partidos;
    private ManejadorPartidos() {
        partidos = new HashMap<>();
    }

    public static ManejadorPartidos getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorPartidos();
        }
        return instancia;
    }

    public void altaPartido(LocalDateTime fechaHora, String nombreCancha,
                            String dirCancha, EnumTipoPartido tipo) {
        Partido nuevoPartido = new Partido(ultimoPartidoId, fechaHora, nombreCancha, dirCancha, tipo);
        partidos.put(ultimoPartidoId, nuevoPartido);
        ++ultimoPartidoId;
    }
}
