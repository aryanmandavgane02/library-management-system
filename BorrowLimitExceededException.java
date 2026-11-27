/**
 * Thrown when a member attempts to borrow beyond their allowed limit.
 */
public class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(String memberId, int max) {
        super(memberId + " has reached the limit of " + max);
    }
}
