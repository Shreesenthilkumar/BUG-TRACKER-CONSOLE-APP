package exceptions;

public class EmptyTitleException extends RuntimeException {
    public EmptyTitleException() {
        super("Issue title cannot be empty");
    }
}
