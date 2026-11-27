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

    public Loan borrow(String memberId, String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        if (!(item instanceof Borrowable borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        if (activeLoans.containsKey(itemId)) {
            throw new ItemNotAvailableException(itemId + " is on loan");
        }
        if (member.hasReachedLimit()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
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

    public int returnItem(String itemId) throws LibraryException {
        findItem(itemId);
        Loan loan = activeLoans.remove(itemId);
        if (loan == null) {
            throw new ItemNotOnLoanException(itemId);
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

    private LibraryItem findItem(String id) throws ItemNotFoundException {
        LibraryItem item = items.get(id);
        if (item == null) {
            throw new ItemNotFoundException(id);
        }
        return item;
    }

    private Member findMember(String id) throws MemberNotFoundException {
        Member member = members.get(id);
        if (member == null) {
            throw new MemberNotFoundException(id);
        }
        return member;
    }
}
