package mk.finki.ukim.studentcomplaintshub.model.exceptions;

public class EmailsAlreadyExistsException extends RuntimeException {
    public EmailsAlreadyExistsException(String email) {
        super("An account with the email: " + email + " already exists.");
    }
}
