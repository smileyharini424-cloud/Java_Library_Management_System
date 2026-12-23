
import java.util.ArrayList;
import java.time.LocalDate;

public class Member {
    private String id;
    private String name;
    private ArrayList<BorrowedBook> borrowedBooks;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<BorrowedBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(14);

        borrowedBooks.add(
            new BorrowedBook(book, issueDate, dueDate)
        );
    }

    public boolean returnBook(String isbn) {
        for (BorrowedBook borrowed : borrowedBooks) {
            if (borrowed.getBook().getIsbn().equals(isbn)) {
                borrowedBooks.remove(borrowed);
                return true;
            }
        }
        return false;
    }

    public static class BorrowedBook {
        private Book book;
        private LocalDate issueDate;
        private LocalDate dueDate;

        public BorrowedBook(Book book, LocalDate issueDate,
                            LocalDate dueDate) {
            this.book = book;
            this.issueDate = issueDate;
            this.dueDate = dueDate;
        }

        public Book getBook() {
            return book;
        }

        public LocalDate getIssueDate() {
            return issueDate;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }
    }
}
