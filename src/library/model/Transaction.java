package library.model;

import java.time.LocalDate;

public class Transaction {
    private String transactionId;
    private String memberId;
    private String bookId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private String status; // "ISSUED" or "RETURNED"

    public Transaction(String transactionId, String memberId, String bookId) {
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.issueDate = LocalDate.now();
        this.status = "ISSUED";
    }

    public void markReturned() {
        this.returnDate = LocalDate.now();
        this.status = "RETURNED";
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-8s | %-8s | %-12s | %-12s | %-10s |",
                transactionId, memberId, bookId, issueDate,
                returnDate != null ? returnDate.toString() : "N/A", status);
    }
}
