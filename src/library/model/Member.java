package library.model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private String email;
    private List<String> issuedBookIds;

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.issuedBookIds = new ArrayList<>();
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<String> getIssuedBookIds() { return issuedBookIds; }

    public void issueBook(String bookId) { issuedBookIds.add(bookId); }
    public void returnBook(String bookId) { issuedBookIds.remove(bookId); }

    @Override
    public String toString() {
        return String.format("| %-8s | %-20s | %-30s | %-5s books issued |",
                memberId, name, email, issuedBookIds.size());
    }
}
