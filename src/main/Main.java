package main;

import library.service.LibraryService;

import java.util.Scanner;

public class Main {

    static LibraryService service = new LibraryService();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      LIBRARY MANAGEMENT SYSTEM       ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Load sample data for demo
        service.loadSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1  -> handleAddBook();
                case 2  -> handleRemoveBook();
                case 3  -> service.displayAllBooks();
                case 4  -> handleSearchBooks();
                case 5  -> handleRegisterMember();
                case 6  -> service.displayAllMembers();
                case 7  -> handleIssueBook();
                case 8  -> handleReturnBook();
                case 9  -> service.displayTransactions();
                case 0  -> { running = false; System.out.println("\n  Goodbye! Exiting Library System."); }
                default -> System.out.println("  [Error] Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    // ─── MENU ──────────────────────────────────────────────────────────

    static void printMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MAIN MENU           │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Add Book                │");
        System.out.println("│  2. Remove Book             │");
        System.out.println("│  3. View All Books          │");
        System.out.println("│  4. Search Books            │");
        System.out.println("│  5. Register Member         │");
        System.out.println("│  6. View All Members        │");
        System.out.println("│  7. Issue Book              │");
        System.out.println("│  8. Return Book             │");
        System.out.println("│  9. Transaction History     │");
        System.out.println("│  0. Exit                    │");
        System.out.println("└─────────────────────────────┘");
    }

    // ─── HANDLERS ──────────────────────────────────────────────────────

    static void handleAddBook() {
        System.out.println("\n-- Add New Book --");
        String id     = input("  Book ID   : ");
        String title  = input("  Title     : ");
        String author = input("  Author    : ");
        String genre  = input("  Genre     : ");
        service.addBook(id, title, author, genre);
    }

    static void handleRemoveBook() {
        System.out.println("\n-- Remove Book --");
       String id = input("  Book ID: ");
        service.removeBook(id);
    }

  static void handleSearchBooks() {
    System.out.println("\n-- Search Books --");
    String keyword = input("  Enter keyword (title/author/genre): ");
    service.searchBooks(keyword);
}

    static void handleRegisterMember() {
        System.out.println("\n-- Register Member --");
       String id    = input("  Member ID : ");
   String name  = input("  Name      : ");
    String email = input("  Email     : ");
        service.registerMember(id, name, email);
    }

    static void handleIssueBook() {
        System.out.println("\n-- Issue Book --");
        String memberId = input("  Member ID : ");
String bookId   = input("  Book ID   : ");
        service.issueBook(memberId, bookId);
    }

    static void handleReturnBook() {
        System.out.println("\n-- Return Book --");
       String memberId = input("  Member ID : ");
String bookId   = input("  Book ID   : ");
        service.returnBook(memberId, bookId);
    }

    // ─── UTILITY ───────────────────────────────────────────────────────

    static String input(String prompt) {
    System.out.print(prompt);
    System.out.flush();
    return scanner.nextLine().trim();
}
    static int getIntInput(String prompt) {
        System.out.print(prompt);
        System.out.flush();
        try {
            int val = Integer.parseInt(scanner.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
