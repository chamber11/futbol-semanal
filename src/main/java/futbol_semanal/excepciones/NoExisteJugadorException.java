package futbol_semanal.excepciones;

public class NoExisteJugadorException extends RuntimeException {
    public NoExisteJugadorException(String message) {
        super(message);
    }
}
