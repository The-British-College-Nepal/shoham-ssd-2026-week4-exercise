
package exceptions;

/**
 * An exception used to report invalid menu option selection.
 *
 * @author Sudan Pudasaini
 */
public class InvalidOptionException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new InvalidOptionException with null message.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructs a new InvalidOptionException with a descriptive error message.
     *
     * @param message description of why the option was invalid.
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidOptionException with a message and causing exception.
     *
     * @param message description of the error.
     * @param cause underlying cause.
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
