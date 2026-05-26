package exceptions;

public class InvalidSeverityException extends RuntimeException {
    public InvalidSeverityException(String severity) {
        super("Invalid severity level: " + severity);
    }
}
