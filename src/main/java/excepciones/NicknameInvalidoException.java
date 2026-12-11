package excepciones;

public class NicknameInvalidoException extends RuntimeException {
    public NicknameInvalidoException(String message) {
        super(message);
    }
}
