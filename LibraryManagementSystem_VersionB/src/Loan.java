import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {
    private final int bookId;
    private final int memberId;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(int bookId, int memberId,
                LocalDate issueDate, LocalDate dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public boolean isActive() {
        return returnDate == null;
    }

    public void markReturned(LocalDate date) {
        returnDate = date;
    }

    @Override
    public String toString() {
        String returned = returnDate == null
                ? "Not returned"
                : returnDate.toString();

        return String.format(
                "Book ID: %d | Member ID: %d | Issued: %s | Due: %s | Returned: %s",
                bookId, memberId, issueDate, dueDate, returned
        );
    }
}