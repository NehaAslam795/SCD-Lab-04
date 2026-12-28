
/**
 * Custom checked exception for unavailable library books.
 */
public class BookUnavailableException extends Exception {

    public BookUnavailableException(String message) {
        super(message);
    }
}
