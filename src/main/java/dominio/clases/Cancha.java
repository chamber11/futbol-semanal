package dominio.clases;

import dominio.enums.EnumTipoPartidoCancha;
import excepciones.PartidoInvalidoException;

public class Cancha {
    private String nombre;
    private String direccion;
    private EnumTipoPartidoCancha tipo;

    private boolean verificarDatosCancha(String nombre, String direccion, EnumTipoPartidoCancha tipo) {
        if (nombre.isEmpty()) {
            throw new PartidoInvalidoException("El nombre de la cancha no puede estar vacío.");
        }
        if (direccion.isEmpty()) {
            throw new PartidoInvalidoException("La dirección de la cancha no puede estar vacía");
        }
        if (nombre.length() < 3) {
            throw new PartidoInvalidoException("El nombre de la cancha debe tener al menos tres caracteres.");
        }
        if (direccion.length() > 30) {
            throw new PartidoInvalidoException("La dirección es muy larga.");
        }
        return true;
    }

    public Cancha(String nombre, String direccion, EnumTipoPartidoCancha tipo) {
        String nombreNormalizado = nombre.strip();
        String direccionNormalizada = direccion.strip();
        if (verificarDatosCancha(nombreNormalizado, direccionNormalizada, tipo)) {
            this.nombre = nombreNormalizado;
            this.direccion = direccionNormalizada;
            this.tipo = tipo;
        }
    }

    public EnumTipoPartidoCancha getTipo() {
        return this.tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }
}
