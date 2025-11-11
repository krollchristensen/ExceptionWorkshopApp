/**
 * custom checked exception.
 * at den er 'checked' skyldes at den arver fra Exception (ikke RuntimeException).
 */
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
