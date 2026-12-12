package manejadores;

import dominio.clases.Cancha;
import dominio.enums.EnumTipoPartido;
import excepciones.CanchaRepetidaException;

import java.util.ArrayList;
import java.util.List;

public class ManejadorCanchas {
    private static ManejadorCanchas instancia = null;
    private List<Cancha> canchas;
    private ManejadorCanchas() {
        canchas = new ArrayList<>();
    }

    private boolean existeCancha(String nombreCancha, String dirCancha) {
        for (Cancha cancha : canchas) {
            if (nombreCancha.equals(cancha.getNombre()) && dirCancha.equals(cancha.getDireccion())) {
                return true;
            }
        }
        return false;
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

    public void altaCancha(String nombreCancha, String dirCancha, EnumTipoPartido tipo) {
        if (existeCancha(nombreCancha, dirCancha)) {
            throw new CanchaRepetidaException("Ya existe una cancha con ese nombre y dirección en el sistema.");
        }
        Cancha nuevaCancha = new Cancha(nombreCancha, dirCancha, tipo);
        canchas.add(nuevaCancha);
    }
}
