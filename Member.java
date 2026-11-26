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

    public List<Loan> getCurrentLoans() {
        return Collections.unmodifiableList(currentLoans);
    }

    protected List<Loan> getMutableLoans() {
        return currentLoans;
    }
}
