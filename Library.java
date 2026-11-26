import java.util.HashMap;
import java.util.Map;

/**
 * Coordinates the library catalogue, members, active loans, and simulated day.
 */
public class Library {
    private final Map<String, LibraryItem> items;
    private final Map<String, Member> members;
    private final Map<String, Loan> activeLoans;
    private int today;

    public Library() {
        this.items = new HashMap<>();
        this.members = new HashMap<>();
        this.activeLoans = new HashMap<>();
        this.today = 0;
    }

    public int getToday() {
        return today;
    }
}
