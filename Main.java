/**
 * Entry point for the Library Management System.
 */
public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        System.out.println("Library initialized on day " + library.getToday());
    }
}
