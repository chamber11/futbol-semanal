package futbol_semanal.excepciones;

public class PartidoInvalidoException extends RuntimeException {
    public PartidoInvalidoException(String message) {
        super(message);
    }
}
