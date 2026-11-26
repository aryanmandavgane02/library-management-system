/**
 * Represents an active loan of a borrowable item to a member.
 */
public class Loan {
    private final LibraryItem item;
    private final Member member;
    private final int borrowDay;
    private final int dueDay;
    private final int finePerDay;

    public Loan(LibraryItem item, Member member, int borrowDay, int finePerDay) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
        this.finePerDay = finePerDay;
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getBorrowDay() {
        return borrowDay;
    }

    public int getDueDay() {
        return dueDay;
    }

    public int getFinePerDay() {
        return finePerDay;
    }
}
