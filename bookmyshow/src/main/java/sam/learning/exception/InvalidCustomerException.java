package sam.learning.exception;

public class InvalidCustomerException extends RuntimeException{
    public InvalidCustomerException() {
        super("Invalid email");
    }

}
