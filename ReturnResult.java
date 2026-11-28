/**
 * Result of returning a borrowed item, holding any fine owed and an optional auto-reissued loan.
 */
public class ReturnResult {
    private final int fine;
    private final Loan reissuedLoan;

    public ReturnResult(int fine, Loan reissuedLoan) {
        this.fine = fine;
        this.reissuedLoan = reissuedLoan;
    }

    public int getFine() {
        return fine;
    }

    public Loan getReissuedLoan() {
        return reissuedLoan;
    }
}
