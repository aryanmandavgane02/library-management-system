/**
 * Student member with a limit of 3 items and a 14-day loan period.
 */
public class Student extends Member {
    private static final int MAX_ITEMS = 3;
    private static final int LOAN_PERIOD = 14;

    public Student(String id, String name) {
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
