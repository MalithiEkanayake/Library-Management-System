/*
 Version B: AI-Assisted Programming Approach

 ChatGPT was used to assist with:
 - System architecture
 - Data persistence
 - Input validation
 - Search functionality
 - Loan and fine calculation
 - Code refactoring

 The generated code was reviewed, tested and adapted
 before being included in the final project.
*/

import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    private static final Scanner SCANNER =
            new Scanner(System.in);

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
            );

    public static void main(String[] args) {
        LibraryData data = FileManager.load();
        LibraryService service =
                new LibraryService(data);

        int choice;

        do {
            displayMenu();
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addBook(service);
                case 2 -> printList(
                        service.getBooks(),
                        "No books found."
                );
                case 3 -> searchBooks(service);
                case 4 -> updateBook(service);
                case 5 -> removeBook(service);
                case 6 -> registerMember(service);
                case 7 -> printList(
                        service.getMembers(),
                        "No members found."
                );
                case 8 -> issueBook(service);
                case 9 -> returnBook(service);
                case 10 -> printList(
                        service.getActiveLoans(),
                        "No active loans found."
                );
                case 0 -> System.out.println(
                        "Program closed. Data saved."
                );
                default -> System.out.println(
                        "Invalid menu option."
                );
            }

        } while (choice != 0);
    }

    private static void displayMenu() {
        System.out.println(
                "\n===== AI-ASSISTED LIBRARY MANAGEMENT SYSTEM ====="
        );

        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Search Books");
        System.out.println("4. Update Book");
        System.out.println("5. Remove Book");
        System.out.println("6. Register Member");
        System.out.println("7. View Members");
        System.out.println("8. Issue Book");
        System.out.println("9. Return Book");
        System.out.println("10. View Active Loans");
        System.out.println("0. Exit");
    }

    private static void addBook(
            LibraryService service) {

        int id = readPositiveInt("Book ID: ");
        String title = readText("Title: ");
        String author = readText("Author: ");
        String category = readText("Category: ");

        System.out.println(
                service.addBook(
                        id, title, author, category
                )
        );
    }

    private static void searchBooks(
            LibraryService service) {

        String keyword = readText(
                "Enter title, author or category: "
        );

        List<Book> results =
                service.searchBooks(keyword);

        printList(
                results,
                "No matching books found."
        );
    }

    private static void updateBook(
            LibraryService service) {

        int id = readPositiveInt(
                "Book ID to update: "
        );

        String title = readText("New title: ");
        String author = readText("New author: ");
        String category = readText("New category: ");

        System.out.println(
                service.updateBook(
                        id, title, author, category
                )
        );
    }

    private static void removeBook(
            LibraryService service) {

        int id = readPositiveInt("Book ID: ");

        System.out.println(
                service.removeBook(id)
        );
    }

    private static void registerMember(
            LibraryService service) {

        int id = readPositiveInt("Member ID: ");
        String name = readText("Name: ");
        String email = readEmail("Email: ");

        System.out.println(
                service.registerMember(
                        id, name, email
                )
        );
    }

    private static void issueBook(
            LibraryService service) {

        int bookId =
                readPositiveInt("Book ID: ");

        int memberId =
                readPositiveInt("Member ID: ");

        System.out.println(
                service.issueBook(
                        bookId, memberId
                )
        );
    }

    private static void returnBook(
            LibraryService service) {

        int bookId =
                readPositiveInt("Book ID: ");

        int memberId =
                readPositiveInt("Member ID: ");

        System.out.println(
                service.returnBook(
                        bookId, memberId
                )
        );
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input =
                    SCANNER.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Enter a valid integer."
                );
            }
        }
    }

    private static int readPositiveInt(
            String message) {

        while (true) {
            int value = readInt(message);

            if (value > 0)
                return value;

            System.out.println(
                    "Value must be greater than zero."
            );
        }
    }

    private static String readText(
            String message) {

        while (true) {
            System.out.print(message);

            String value =
                    SCANNER.nextLine().trim();

            if (!value.isEmpty())
                return value;

            System.out.println(
                    "This field cannot be empty."
            );
        }
    }

    private static String readEmail(
            String message) {

        while (true) {
            String email = readText(message);

            if (EMAIL_PATTERN.matcher(email).matches())
                return email;

            System.out.println(
                    "Enter a valid email address."
            );
        }
    }

    private static <T> void printList(
            List<T> items,
            String emptyMessage) {

        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }

        items.forEach(System.out::println);
    }
}