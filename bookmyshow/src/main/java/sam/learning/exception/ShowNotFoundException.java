package sam.learning.exception;

public class ShowNotFoundException extends RuntimeException {
    public ShowNotFoundException(Long id) {
        super(
                "show with id not found" + id
        );

    }

}
