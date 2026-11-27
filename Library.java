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

    public Loan borrow(String memberId, String itemId) {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            System.out.println("ERROR item " + itemId + " not found");
            return null;
        }
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("ERROR member " + memberId + " not found");
            return null;
        }
        if (!(item instanceof Borrowable borrowable)) {
            System.out.println("ERROR " + itemId + " cannot be borrowed");
            return null;
        }
        if (activeLoans.containsKey(itemId)) {
            System.out.println("ERROR " + itemId + " is on loan");
            return null;
        }
        if (member.hasReachedLimit()) {
            System.out.println("ERROR " + memberId + " has reached the limit of " + member.getMaxItems());
            return null;
        }

        Loan loan = new Loan(item, member, today, borrowable.getFinePerDay());
        activeLoans.put(itemId, loan);
        member.addLoan(loan);
        return loan;
    }

    public int advance(int days) {
        today += days;
        return today;
    }

    public int returnItem(String itemId) {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            System.out.println("ERROR item " + itemId + " not found");
            return -1;
        }
        Loan loan = activeLoans.remove(itemId);
        if (loan == null) {
            System.out.println("ERROR " + itemId + " is not on loan");
            return -1;
        }
        loan.getMember().removeLoan(loan);
        return loan.calculateFine(today);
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
