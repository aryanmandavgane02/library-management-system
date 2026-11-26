/**
 * Staff member with a limit of 4 items and a 21-day loan period.
 */
public class Staff extends Member {
    private static final int MAX_ITEMS = 4;
    private static final int LOAN_PERIOD = 21;

    public Staff(String id, String name) {
        super(id, name);
    }

    @Override
    public int getMaxItems() {
        return MAX_ITEMS;
    }

    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }
}
