import java.util.*;

public class BookManager {
    private List<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void menu() {
        int choice;
        do {
            System.out.println("\n----- BOOK MANAGEMENT MENU -----");
            System.out.println("1. Enter book list");
            System.out.println("2. Show book list");
            System.out.println("3. Sort books by price (ascending)");
            System.out.println("4. Sort books by publication year (descending)");
            System.out.println("5. Search books by author");
            System.out.println("6. Exit");
            System.out.print("Please select an option: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> enterBooks();
                case 2 -> showBooks();
                case 3 -> sortByPrice();
                case 4 -> sortByYear();
                case 5 -> searchByAuthor();
                case 6 -> System.out.println("Exiting program.");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 6);
    }

    private void enterBooks() {
        System.out.print("Enter number of books: ");
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Book " + (i + 1));
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("Publication Year: ");
            int year = Integer.parseInt(scanner.nextLine());
            System.out.print("Price: ");
            double price = Double.parseDouble(scanner.nextLine());
            books.add(new Book(title, author, year, price));
        }
    }

    private void showBooks() {
        if (books.isEmpty()) {
            System.out.println("Book list is empty.");
            return;
        }
        System.out.printf("%-30s %-20s %-10s %-10s\n", "Title", "Author", "Year", "Price");
        for (Book b : books) {
            b.display();
        }
    }

    private void sortByPrice() {
        books.sort(Comparator.comparingDouble(Book::getPrice));
        System.out.println("Books sorted by price (ascending).");
    }

    private void sortByYear() {
        books.sort(Comparator.comparingInt(Book::getPublishYear).reversed());
        System.out.println("Books sorted by publication year (descending).");
    }

    private void searchByAuthor() {
        System.out.print("Enter author's name to search: ");
        String name = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(name)) {
                if (!found) {
                    System.out.printf("%-30s %-20s %-10s %-10s\n", "Title", "Author", "Year", "Price");
                }
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by that author.");
        }
    }
}

