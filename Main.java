/**
 * Entry point for the Library Management System.
 * Step 7: Hand-test item and member hierarchies directly from main.
 */
public class Main {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book("B1", "Introduction to Algorithms", "Cormen"),
            new Magazine("M1", "Resonance", "Oct 2026"),
            new ReferenceBook("R1", "Mahabharata", "Vyasa")
        };

        for (LibraryItem item : items) {
            if (item instanceof Borrowable borrowable) {
                System.out.println(item.getId() + " (" + item.getType() + ") - "
                        + item.getTitle() + " | finePerDay=" + borrowable.getFinePerDay());
            } else {
                System.out.println(item.getId() + " (" + item.getType() + ") - "
                        + item.getTitle() + " | not borrowable");
            }
        }

        Member[] members = {
            new Student("S1", "Ananya Rao"),
            new Staff("T1", "Ravi Kumar"),
            new Faculty("F1", "Meera Iyer")
        };

        for (Member member : members) {
            System.out.println(member.getId() + " (" + member.getClass().getSimpleName() + ") - "
                    + member.getName() + " | maxItems=" + member.getMaxItems()
                    + ", loanPeriod=" + member.getLoanPeriod());
        }
    }
}
