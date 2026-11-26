import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Coordinates the library catalogue, members, active loans, and simulated day.
 */
public class Library {
    private final Map<String, LibraryItem> items;
    private final Map<String, Member> members;
    private final Map<String, Loan> activeLoans;
    private int today;

    public Library() {
        this.items = new TreeMap<>();
        this.members = new HashMap<>();
        this.activeLoans = new HashMap<>();
        this.today = 0;
    }

    public int getToday() {
        return today;
    }

    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public List<LibraryItem> getInventory() {
        return new ArrayList<>(items.values());
    }

    public String getStatus(LibraryItem item) {
        if (!(item instanceof Borrowable)) {
            return "NOT_BORROWABLE";
        }
        Loan loan = activeLoans.get(item.getId());
        if (loan != null) {
            return "ON_LOAN|" + loan.getMember().getId();
        }
        return "AVAILABLE";
    }
}
