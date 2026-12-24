package futbol_semanal.dominio.clases;

import futbol_semanal.dominio.enums.EnumTipoPartido;
import futbol_semanal.excepciones.CanchaInvalidaException;

public class Cancha {
    private String nombre;
    private String direccion;
    private EnumTipoPartido tipo;

    private boolean verificarDatosCancha(String nombre, String direccion) {
        if (nombre.isEmpty()) {
            throw new CanchaInvalidaException("El nombre de la cancha no puede estar vacío.");
        }
        if (nombre.length() > 30) {
            throw new CanchaInvalidaException("El nombre de la cancha es muy largo.");
        }
        if (direccion.isEmpty()) {
            throw new CanchaInvalidaException("La dirección de la cancha no puede estar vacía");
        }
        if (nombre.length() < 3) {
            throw new CanchaInvalidaException("El nombre de la cancha debe tener al menos tres caracteres.");
        }
        if (direccion.length() < 3) {
            throw new CanchaInvalidaException("La direccion de la cancha debe tener al menos tres caracteres.");
        }
        if (direccion.length() > 30) {
            throw new CanchaInvalidaException("La dirección es muy larga.");
        }
        return true;
    }

    public Cancha(String nombre, String direccion, EnumTipoPartido tipo) {
        String nombreNormalizado = nombre.strip();
        String direccionNormalizada = direccion.strip();
        if (verificarDatosCancha(nombreNormalizado, direccionNormalizada)) {
            this.nombre = nombreNormalizado;
            this.direccion = direccionNormalizada;
            this.tipo = tipo;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public EnumTipoPartido getTipo() {
        return this.tipo;
    }

}
