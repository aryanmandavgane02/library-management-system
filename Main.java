import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Entry point and command loop for the Library Management System.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        Library library = new Library();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue;
            }
            try {
                handleCommand(library, line);
            } catch (LibraryException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
    }

    private static void handleCommand(Library library, String line) throws LibraryException {
        String[] parts = line.split("\\|", -1);
        String cmd = parts[0];

        switch (cmd) {
            case "ADD_BOOK":
                library.addItem(new Book(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_MAGAZINE":
                library.addItem(new Magazine(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_REFERENCE":
                library.addItem(new ReferenceBook(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_MEMBER":
                library.addMember(createMember(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "BORROW":
                Loan loan = library.borrow(parts[1], parts[2]);
                System.out.println("OK due on day " + loan.getDueDay());
                break;
            case "RETURN":
                int fine = library.returnItem(parts[1]);
                System.out.println("OK fine " + fine);
                break;
            case "ADVANCE":
                int newDay = library.advance(Integer.parseInt(parts[1]));
                System.out.println("OK today is day " + newDay);
                break;
            case "INVENTORY":
                printInventory(library);
                break;
            default:
                break;
        }
    }

    private static Member createMember(String id, String name, String type) {
        return switch (type) {
            case "STUDENT" -> new Student(id, name);
            case "STAFF" -> new Staff(id, name);
            case "FACULTY" -> new Faculty(id, name);
            default -> throw new IllegalArgumentException("Unknown member type: " + type);
        };
    }

    private static void printInventory(Library library) {
        List<LibraryItem> inventory = library.getInventory();
        if (inventory.isEmpty()) {
            System.out.println("NONE");
            return;
        }
        for (LibraryItem item : inventory) {
            System.out.println(item.getId() + "|" + item.getType() + "|" + library.getStatus(item));
        }
    }
}
