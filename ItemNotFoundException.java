/**
 * Thrown when an item ID does not exist in the library catalogue.
 */
public class ItemNotFoundException extends LibraryException {
    public ItemNotFoundException(String itemId) {
        super("item " + itemId + " not found");
    }
}
