package excepciones;

public class NoAgregaJugadorException extends RuntimeException {
    public NoAgregaJugadorException(String message) {
        super(message);
    }
}
