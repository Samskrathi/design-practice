package sam.learning.exception;

public class EmailAlreadyPresentException extends RuntimeException {
    public EmailAlreadyPresentException() {
        super("Email already exists");
    }
}
