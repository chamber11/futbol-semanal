package futbol_semanal.excepciones;

public class VotoInvalidoException extends RuntimeException {
    public VotoInvalidoException(String message) {
        super(message);
    }
}
