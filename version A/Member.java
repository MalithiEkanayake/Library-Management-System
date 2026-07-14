import java.util.ArrayList;

public class Member {
    private final int id;
    private final String name;
    private final ArrayList<Integer> borrowedBookIds;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        borrowedBookIds = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void borrowBook(int bookId) {
        borrowedBookIds.add(bookId);
    }

    public boolean returnBook(int bookId) {
        return borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    public boolean hasBook(int bookId) {
        return borrowedBookIds.contains(bookId);
    }

    @Override
    public String toString() {
        return "Member ID: " + id + " | Name: " + name +
                " | Borrowed Books: " + borrowedBookIds;
    }
}