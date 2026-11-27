import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class representing a library member.
 */
public abstract class Member {
    private final String id;
    private final String name;
    private final List<Loan> currentLoans;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.currentLoans = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract int getMaxItems();

    public abstract int getLoanPeriod();

    public boolean hasReachedLimit() {
        return currentLoans.size() >= getMaxItems();
    }

    public List<Loan> getCurrentLoans() {
        return Collections.unmodifiableList(currentLoans);
    }

    public void addLoan(Loan loan) {
        currentLoans.add(loan);
    }

    public void removeLoan(Loan loan) {
        currentLoans.remove(loan);
    }

    public boolean holds(LibraryItem item) {
        for (Loan loan : currentLoans) {
            if (loan.getItem().getId().equals(item.getId())) {
                return true;
            }
        }
        return false;
    }
}
