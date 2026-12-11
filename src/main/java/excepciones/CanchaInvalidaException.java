package excepciones;

public class CanchaInvalidaException extends RuntimeException {
    public CanchaInvalidaException(String message) {
        super(message);
    }
}
