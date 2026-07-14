import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();

    public void addBook(int id, String title, String author) {
        if (findBook(id) != null) {
            System.out.println("A book with this ID already exists.");
            return;
        }

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books are available.");
            return;
        }

        System.out.println("\n--- Book List ---");
        for (Book book : books)
            System.out.println(book);
    }

    public void searchBooks(String keyword) {
        boolean found = false;
        keyword = keyword.toLowerCase();

        System.out.println("\n--- Search Results ---");

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword)) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found)
            System.out.println("No matching books were found.");
    }

    public void removeBook(int id) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isAvailable()) {
            System.out.println("An issued book cannot be removed.");
        } else {
            books.remove(book);
            System.out.println("Book removed successfully.");
        }
    }

    public void registerMember(int id, String name) {
        if (findMember(id) != null) {
            System.out.println("A member with this ID already exists.");
            return;
        }

        members.add(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No members are registered.");
            return;
        }

        System.out.println("\n--- Member List ---");
        for (Member member : members)
            System.out.println(member);
    }

    public void issueBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (member == null) {
            System.out.println("Member not found.");
        } else if (!book.isAvailable()) {
            System.out.println("The book is already issued.");
        } else {
            book.setAvailable(false);
            member.borrowBook(bookId);
            System.out.println("Book issued successfully.");
        }
    }

    public void returnBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (member == null) {
            System.out.println("Member not found.");
        } else if (!member.hasBook(bookId)) {
            System.out.println("This member has not borrowed this book.");
        } else {
            member.returnBook(bookId);
            book.setAvailable(true);
            System.out.println("Book returned successfully.");
        }
    }

    private Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id)
                return book;
        }

        return null;
    }

    private Member findMember(int id) {
        for (Member member : members) {
            if (member.getId() == id)
                return member;
        }

        return null;
    }
}