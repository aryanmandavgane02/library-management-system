import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;

/**
 * Coordinates the library catalogue, members, active loans, reservations, and simulated day.
 */
public class Library {
    private final Map<String, LibraryItem> items;
    private final Map<String, Member> members;
    private final Map<String, Loan> activeLoans;
    private final Map<String, Queue<Member>> reservations;
    private int today;

    public Library() {
        this.items = new HashMap<>();
        this.members = new HashMap<>();
        this.activeLoans = new HashMap<>();
        this.reservations = new HashMap<>();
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
        Queue<Member> queue = reservations.get(itemId);
        if (queue != null) {
            queue.remove(member);
            if (queue.isEmpty()) {
                reservations.remove(itemId);
            }
        }
        return loan;
    }

    public void reserve(String memberId, String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        if (!activeLoans.containsKey(itemId)) {
            throw new ReservationNotAllowedException(itemId + " is available");
        }
        if (member.holds(item)) {
            throw new ReservationNotAllowedException(memberId + " already has " + itemId);
        }

        Queue<Member> queue = reservations.computeIfAbsent(itemId, key -> new LinkedList<>());
        if (queue.contains(member)) {
            throw new ReservationNotAllowedException(memberId + " already reserved " + itemId);
        }
        queue.add(member);
    }

    public int advance(int days) {
        today += days;
        return today;
    }

    public ReturnResult returnItem(String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        Loan loan = activeLoans.remove(itemId);
        if (loan == null) {
            throw new ItemNotOnLoanException(itemId);
        }
        loan.getMember().removeLoan(loan);
        int fine = loan.calculateFine(today);
        Loan reissuedLoan = issueToNextInQueue(item);
        return new ReturnResult(fine, reissuedLoan);
    }

    private Loan issueToNextInQueue(LibraryItem item) {
        Queue<Member> queue = reservations.get(item.getId());
        if (queue == null) {
            return null;
        }

        Iterator<Member> iterator = queue.iterator();
        while (iterator.hasNext()) {
            Member candidate = iterator.next();
            if (!candidate.hasReachedLimit()) {
                iterator.remove();
                if (queue.isEmpty()) {
                    reservations.remove(item.getId());
                }
                Loan nextLoan = new Loan(item, candidate, today, ((Borrowable) item).getFinePerDay());
                activeLoans.put(item.getId(), nextLoan);
                candidate.addLoan(nextLoan);
                return nextLoan;
            }
        }
        return null;
    }

    public List<LibraryItem> search(String text) {
        String query = text.toLowerCase(Locale.ROOT);
        List<LibraryItem> matches = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase(Locale.ROOT).contains(query)) {
                matches.add(item);
            }
        }
        matches.sort(Comparator.comparing(LibraryItem::getTitle)
                .thenComparing(LibraryItem::getId));
        return matches;
    }

    public List<Loan> getLoansOf(String memberId) throws LibraryException {
        Member member = findMember(memberId);
        List<Loan> result = new ArrayList<>(member.getCurrentLoans());
        result.sort(Comparator.comparingInt(Loan::getDueDay)
                .thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    public List<Loan> getOverdueLoans() {
        List<Loan> overdue = new ArrayList<>();
        for (Loan loan : activeLoans.values()) {
            if (loan.isOverdue(today)) {
                overdue.add(loan);
            }
        }
        overdue.sort(Comparator.comparingInt((Loan loan) -> loan.getDaysLate(today))
                .reversed()
                .thenComparing(loan -> loan.getItem().getId()));
        return overdue;
    }

    public List<LibraryItem> getInventory() {
        List<LibraryItem> inventory = new ArrayList<>(items.values());
        inventory.sort(Comparator.comparing(LibraryItem::getId));
        return inventory;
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
