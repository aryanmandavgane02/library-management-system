/**
 * Thrown when a reservation violates reservation rules.
 */
public class ReservationNotAllowedException extends LibraryException {
    public ReservationNotAllowedException(String message) {
        super(message);
    }
}
