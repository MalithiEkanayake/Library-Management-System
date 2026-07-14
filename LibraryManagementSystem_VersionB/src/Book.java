import java.io.Serializable;

public class Book implements Serializable {
    private final int id;
    private String title;
    private String author;
    private String category;
    private BookStatus status;

    public Book(int id, String title, String author, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        status = BookStatus.AVAILABLE;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public BookStatus getStatus() { return status; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setStatus(BookStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Title: %s | Author: %s | Category: %s | Status: %s",
                id, title, author, category, status
        );
    }
}