/**
 * Represents a borrowable book in the library.
 */
public class Book extends LibraryItem implements Borrowable {
    private static final int FINE_PER_DAY = 2;
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getType() {
        return "BOOK";
    }

    @Override
    public int getFinePerDay() {
        return FINE_PER_DAY;
    }
}
