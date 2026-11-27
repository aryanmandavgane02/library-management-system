/**
 * Thrown when an item cannot be borrowed (non-borrowable or already on loan).
 */
public class ItemNotAvailableException extends LibraryException {
    public ItemNotAvailableException(String message) {
        super(message);
    }
}
