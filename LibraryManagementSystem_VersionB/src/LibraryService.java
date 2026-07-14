import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class LibraryService {
    private static final int LOAN_DAYS = 14;
    private static final double FINE_PER_DAY = 10.0;

    private final LibraryData data;

    public LibraryService(LibraryData data) {
        this.data = data;
    }

    public String addBook(int id, String title,
                          String author, String category) {
        if (findBook(id) != null)
            return "Book ID already exists.";

        data.getBooks().add(
                new Book(id, title, author, category)
        );

        save();
        return "Book added successfully.";
    }

    public String updateBook(int id, String title,
                             String author, String category) {
        Book book = findBook(id);

        if (book == null)
            return "Book not found.";

        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);

        save();
        return "Book updated successfully.";
    }

    public String removeBook(int id) {
        Book book = findBook(id);

        if (book == null)
            return "Book not found.";

        if (book.getStatus() == BookStatus.ISSUED)
            return "Issued books cannot be removed.";

        data.getBooks().remove(book);
        save();

        return "Book removed successfully.";
    }

    public List<Book> getBooks() {
        return data.getBooks();
    }

    public List<Book> searchBooks(String keyword) {
        String searchValue =
                keyword.toLowerCase(Locale.ROOT);

        return data.getBooks()
                .stream()
                .filter(book ->
                        book.getTitle()
                                .toLowerCase(Locale.ROOT)
                                .contains(searchValue)
                                || book.getAuthor()
                                .toLowerCase(Locale.ROOT)
                                .contains(searchValue)
                                || book.getCategory()
                                .toLowerCase(Locale.ROOT)
                                .contains(searchValue))
                .collect(Collectors.toList());
    }

    public String registerMember(int id,
                                 String name,
                                 String email) {
        if (findMember(id) != null)
            return "Member ID already exists.";

        boolean emailExists = data.getMembers()
                .stream()
                .anyMatch(member ->
                        member.getEmail()
                                .equalsIgnoreCase(email));

        if (emailExists)
            return "Email address is already registered.";

        data.getMembers().add(
                new Member(id, name, email)
        );

        save();
        return "Member registered successfully.";
    }

    public List<Member> getMembers() {
        return data.getMembers();
    }

    public String issueBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null)
            return "Book not found.";

        if (member == null)
            return "Member not found.";

        if (book.getStatus() == BookStatus.ISSUED)
            return "Book is already issued.";

        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(LOAN_DAYS);

        Loan loan = new Loan(
                bookId, memberId, today, dueDate
        );

        data.getLoans().add(loan);
        book.setStatus(BookStatus.ISSUED);

        save();

        return "Book issued successfully. Due date: "
                + dueDate;
    }

    public String returnBook(int bookId, int memberId) {
        Book book = findBook(bookId);

        if (book == null)
            return "Book not found.";

        Loan loan = findActiveLoan(bookId, memberId);

        if (loan == null)
            return "No active loan was found for this book and member.";

        LocalDate today = LocalDate.now();

        loan.markReturned(today);
        book.setStatus(BookStatus.AVAILABLE);

        long lateDays = Math.max(
                0,
                ChronoUnit.DAYS.between(
                        loan.getDueDate(), today
                )
        );

        double fine = lateDays * FINE_PER_DAY;

        save();

        if (fine == 0)
            return "Book returned successfully. No fine.";

        return String.format(
                "Book returned. Late by %d day(s). Fine: LKR %.2f",
                lateDays, fine
        );
    }

    public List<Loan> getActiveLoans() {
        return data.getLoans()
                .stream()
                .filter(Loan::isActive)
                .collect(Collectors.toList());
    }

    private Book findBook(int id) {
        return data.getBooks()
                .stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private Member findMember(int id) {
        return data.getMembers()
                .stream()
                .filter(member -> member.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private Loan findActiveLoan(int bookId,
                                int memberId) {
        return data.getLoans()
                .stream()
                .filter(loan ->
                        loan.getBookId() == bookId
                                && loan.getMemberId() == memberId
                                && loan.isActive())
                .findFirst()
                .orElse(null);
    }

    private void save() {
        FileManager.save(data);
    }
}