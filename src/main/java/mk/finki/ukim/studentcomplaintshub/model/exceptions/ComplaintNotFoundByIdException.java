package mk.finki.ukim.studentcomplaintshub.model.exceptions;

public class ComplaintNotFoundByIdException extends RuntimeException {
    public ComplaintNotFoundByIdException(Long id) {
        super("Complaint with id:" + id + " doesn't exist");
    }
}
