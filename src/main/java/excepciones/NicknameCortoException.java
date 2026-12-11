package excepciones;

public class NicknameCortoException extends RuntimeException {
    public NicknameCortoException(String message) {
        super(message);
    }
}
