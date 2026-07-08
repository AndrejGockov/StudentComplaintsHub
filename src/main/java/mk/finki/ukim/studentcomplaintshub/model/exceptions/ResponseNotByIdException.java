package mk.finki.ukim.studentcomplaintshub.model.exceptions;

public class ResponseNotByIdException extends RuntimeException {
    public ResponseNotByIdException(Long id) {
        super("Response with id:" + id + " doesn't exist");
    }
}
