package mk.finki.ukim.studentcomplaintshub.model.exceptions;

public class InvalidUserCredentialsException extends RuntimeException {
    public InvalidUserCredentialsException() {
        super("Invalid credentials. Please try again.");
    }
}
