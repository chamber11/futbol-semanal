package dominio.clases;

import excepciones.PartidoInvalidoException;

public class Cancha {
    private String nombre;
    private String direccion;

    private boolean verificarDatosCancha(String nombre, String direccion) {
        if (nombre.isEmpty()) {
            throw new PartidoInvalidoException("El nombre de la cancha no puede estar vacío.");
        }
        else if (direccion.isEmpty()) {
            throw new PartidoInvalidoException("La dirección de la cancha no puede estar vacía");
        }
        else if (nombre.length() < 3) {
            throw new PartidoInvalidoException("El nombre de la cancha debe tener al menos tres caracteres.");
        }
        else if (direccion.length() > 30) {
            throw new PartidoInvalidoException("La dirección es muy larga.");
        }
        return true;
    }

    public Cancha(String nombre, String direccion) {
        String nombreNormalizado = nombre.strip();
        String direccionNormalizada = direccion.strip();
        if (verificarDatosCancha(nombreNormalizado, direccionNormalizada)) {
            this.nombre = nombreNormalizado;
            this.direccion = direccionNormalizada;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }
}
