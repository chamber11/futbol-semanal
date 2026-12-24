package futbol_semanal.manejadores;

import futbol_semanal.dominio.clases.Cancha;
import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.CanchaRepetidaException;

import java.util.ArrayList;
import java.util.List;

public class ManejadorCanchas {
    private static ManejadorCanchas instancia = null;
    private List<Cancha> canchas;
    private ManejadorCanchas() {
        canchas = new ArrayList<>();
    }

    private Cancha buscarCancha(String nombreCancha, String dirCancha) {
        String nombreNormalizado = nombreCancha.strip();
        String dirNormalizada = dirCancha.strip();
        for (Cancha cancha : canchas) {
            if (nombreNormalizado.equalsIgnoreCase(cancha.getNombre()) && dirNormalizada.equalsIgnoreCase(cancha.getDireccion())) {
                return cancha;
            }
        }
        return null;
    }

    // SOLO PARA TESTING.
    static ManejadorCanchas resetManejador() {
        instancia = null;
        return getInstancia();
    }

    public static ManejadorCanchas getInstancia() {
        if (instancia == null) {
            instancia = new ManejadorCanchas();
        }
        return instancia;
    }

    // Devuelve la cancha registrada con ese nombre y dirección, o null si no existe.
    public Cancha getCancha(String nombreCancha, String dirCancha) {
        return buscarCancha(nombreCancha, dirCancha);
    }

    public void altaCancha(String nombreCancha, String dirCancha, EnumTipoPartido tipo) {
        if (buscarCancha(nombreCancha, dirCancha) != null) {
            throw new CanchaRepetidaException("Ya existe una cancha con ese nombre y dirección en el sistema.");
        }
        Cancha nuevaCancha = new Cancha(nombreCancha, dirCancha, tipo);
        canchas.add(nuevaCancha);
    }
}
