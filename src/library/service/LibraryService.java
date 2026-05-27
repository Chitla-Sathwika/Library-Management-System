package library.service;

import library.model.Book;
import library.model.Member;
import library.model.Transaction;

import java.util.*;
import java.util.stream.Collectors;

public class LibraryService {

    // Using HashMap for O(1) lookups - demonstrates Collections knowledge
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private int transactionCounter = 1;

    // ─── BOOK OPERATIONS ───────────────────────────────────────────────

    public boolean addBook(String bookId, String title, String author, String genre) {
        if (books.containsKey(bookId)) {
            System.out.println("  [Error] Book ID already exists.");
            return false;
        }
        books.put(bookId, new Book(bookId, title, author, genre));
        System.out.println("  [Success] Book added: " + title);
        return true;
    }

    public boolean removeBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("  [Error] Book not found.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("  [Error] Cannot remove an issued book.");
            return false;
        }
        books.remove(bookId);
        System.out.println("  [Success] Book removed.");
        return true;
    }

    public void displayAllBooks() {
    if (books.isEmpty()) {
        System.out.println("  No books in library.");
        return;
    }
    printBookHeader();
    books.values().forEach(System.out::println);
    printDivider();
    System.out.println("  (Press Enter to continue)");
    new java.util.Scanner(System.in).nextLine();
}

    public void searchBooks(String keyword) {
        String kw = keyword.toLowerCase();
        List<Book> results = books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(kw)
                          || b.getAuthor().toLowerCase().contains(kw)
                          || b.getGenre().toLowerCase().contains(kw))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("  No books found for: " + keyword);
            return;
        }
        printBookHeader();
        results.forEach(System.out::println);
        printDivider();
    }

    // ─── MEMBER OPERATIONS ─────────────────────────────────────────────

    public boolean registerMember(String memberId, String name, String email) {
        if (members.containsKey(memberId)) {
            System.out.println("  [Error] Member ID already exists.");
            return false;
        }
        members.put(memberId, new Member(memberId, name, email));
        System.out.println("  [Success] Member registered: " + name);
        return true;
    }

    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("  No members registered.");
            return;
        }
        System.out.println("+----------+----------------------+--------------------------------+--------------------+");
        System.out.println("| ID       | Name                 | Email                          | Issued             |");
        System.out.println("+----------+----------------------+--------------------------------+--------------------+");
        members.values().forEach(System.out::println);
        System.out.println("+----------+----------------------+--------------------------------+--------------------+");
        System.out.println("  (Press Enter to continue)");
        new java.util.Scanner(System.in).nextLine();
    }

    // ─── ISSUE & RETURN ────────────────────────────────────────────────

    public boolean issueBook(String memberId, String bookId) {
        Member member = members.get(memberId);
        Book book = books.get(bookId);

        if (member == null) { System.out.println("  [Error] Member not found."); return false; }
        if (book == null)   { System.out.println("  [Error] Book not found.");   return false; }
        if (!book.isAvailable()) { System.out.println("  [Error] Book is already issued."); return false; }
        if (member.getIssuedBookIds().size() >= 3) {
            System.out.println("  [Error] Member has reached the maximum limit of 3 books.");
            return false;
        }

        book.setAvailable(false);
        member.issueBook(bookId);
        String txnId = "TXN" + String.format("%04d", transactionCounter++);
        transactions.add(new Transaction(txnId, memberId, bookId));

        System.out.println("  [Success] Book issued! Transaction ID: " + txnId);
        return true;
    }

    public boolean returnBook(String memberId, String bookId) {
        Member member = members.get(memberId);
        Book book = books.get(bookId);

        if (member == null) { System.out.println("  [Error] Member not found."); return false; }
        if (book == null)   { System.out.println("  [Error] Book not found.");   return false; }
        if (!member.getIssuedBookIds().contains(bookId)) {
            System.out.println("  [Error] This book was not issued to this member.");
            return false;
        }

        book.setAvailable(true);
        member.returnBook(bookId);

        // Mark transaction as returned
        transactions.stream()
                .filter(t -> t.getMemberId().equals(memberId)
                          && t.getBookId().equals(bookId)
                          && t.getStatus().equals("ISSUED"))
                .findFirst()
                .ifPresent(Transaction::markReturned);

        System.out.println("  [Success] Book returned successfully.");
        return true;
    }

    // ─── TRANSACTION HISTORY ───────────────────────────────────────────

    public void displayTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("  No transactions yet.");
            return;
        }
        System.out.println("+------------+----------+----------+--------------+--------------+------------+");
        System.out.println("| TxnID      | MemberID | BookID   | Issue Date   | Return Date  | Status     |");
        System.out.println("+------------+----------+----------+--------------+--------------+------------+");
        transactions.forEach(System.out::println);
        System.out.println("+------------+----------+----------+--------------+--------------+------------+");
    }

    // ─── HELPERS ───────────────────────────────────────────────────────

    private void printBookHeader() {
        System.out.println("+----------+--------------------------------+----------------------+-----------------+------------+");
        System.out.println("| ID       | Title                          | Author               | Genre           | Status     |");
        System.out.println("+----------+--------------------------------+----------------------+-----------------+------------+");
    }

    private void printDivider() {
        System.out.println("+----------+--------------------------------+----------------------+-----------------+------------+");
    }

    public void loadSampleData() {
        addBook("B001", "Clean Code", "Robert C. Martin", "Programming");
        addBook("B002", "The Pragmatic Programmer", "Andrew Hunt", "Programming");
        addBook("B003", "Design Patterns", "Gang of Four", "Programming");
        addBook("B004", "Effective Java", "Joshua Bloch", "Java");
        addBook("B005", "Harry Potter and the Sorcerer", "J.K. Rowling", "Fiction");

        registerMember("M001", "Sathwika Chitla", "sathwika@email.com");
        registerMember("M002", "Ravi Kumar", "ravi@email.com");
    }
}
