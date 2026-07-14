import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            displayMenu();
            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    int bookId = readInt(scanner, "Enter book ID: ");
                    String title = readText(scanner, "Enter title: ");
                    String author = readText(scanner, "Enter author: ");
                    library.addBook(bookId, title, author);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    String keyword = readText(scanner, "Enter book title: ");
                    library.searchBooks(keyword);
                    break;

                case 4:
                    int removeId = readInt(scanner, "Enter book ID: ");
                    library.removeBook(removeId);
                    break;

                case 5:
                    int memberId = readInt(scanner, "Enter member ID: ");
                    String memberName = readText(scanner, "Enter member name: ");
                    library.registerMember(memberId, memberName);
                    break;

                case 6:
                    library.displayMembers();
                    break;

                case 7:
                    int issueBookId = readInt(scanner, "Enter book ID: ");
                    int issueMemberId = readInt(scanner, "Enter member ID: ");
                    library.issueBook(issueBookId, issueMemberId);
                    break;

                case 8:
                    int returnBookId = readInt(scanner, "Enter book ID: ");
                    int returnMemberId = readInt(scanner, "Enter member ID: ");
                    library.returnBook(returnBookId, returnMemberId);
                    break;

                case 0:
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Search Book");
        System.out.println("4. Remove Book");
        System.out.println("5. Register Member");
        System.out.println("6. View Members");
        System.out.println("7. Issue Book");
        System.out.println("8. Return Book");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty())
                return input;

            System.out.println("This field cannot be empty.");
        }
    }
}