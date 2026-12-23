
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.*;

public class Library {

    private HashMap<String, Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new HashMap<>();
        members = new ArrayList<>();
        loadData();
    }

    // Add a book
    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book already exists!");
            return;
        }

        books.put(book.getIsbn(), book);
        saveData();
        System.out.println("Book added successfully!");
    }

    // Register a member
    public void addMember(Member member) {
        if (findMember(member.getId()) != null) {
            System.out.println("Member already exists!");
            return;
        }

        members.add(member);
        saveData();
        System.out.println("Member registered successfully!");
    }

    // Search books by title or author
    public void searchBook(String keyword) {
        boolean found = false;

        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))
                    || book.getAuthor().toLowerCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))) {

                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // Issue a book
    public void issueBook(String isbn, String memberId) {
        Book book = books.get(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Book or member not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.setAvailable(false);
        member.borrowBook(book);

        saveData();

        System.out.println("Book issued successfully!");
        System.out.println("Issue Date: " + LocalDate.now());
        System.out.println("Due Date: " +
                LocalDate.now().plusDays(14));
    }

    // Return a book
    public void returnBook(String isbn, String memberId) {
        Member member = findMember(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid member or book!");
            return;
        }

        if (member.returnBook(isbn)) {
            book.setAvailable(true);
            saveData();
            System.out.println("Book returned successfully!");
        } else {
            System.out.println(
                "This member has not borrowed this book."
            );
        }
    }

    // Find member
    private Member findMember(String memberId) {
        for (Member member : members) {
            if (member.getId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    // List books sorted by title
    public void listBooks() {
        ArrayList<Book> sortedBooks =
                new ArrayList<>(books.values());

        sortedBooks.sort(
            Comparator.comparing(
                Book::getTitle,
                String.CASE_INSENSITIVE_ORDER
            )
        );

        System.out.println("\nBooks Sorted by Title:");

        for (Book book : sortedBooks) {
            System.out.println(book);
        }

        if (sortedBooks.isEmpty()) {
            System.out.println("No books found.");
        }
    }

    // List borrowed books sorted by due date
    public void listBorrowedBooksSortedByDueDate() {
        ArrayList<Member.BorrowedBook> borrowedBooks =
                new ArrayList<>();

        for (Member member : members) {
            borrowedBooks.addAll(member.getBorrowedBooks());
        }

        borrowedBooks.sort(
            Comparator.comparing(
                Member.BorrowedBook::getDueDate
            )
        );

        System.out.println("\nBooks Sorted by Due Date:");

        for (Member.BorrowedBook borrowed : borrowedBooks) {
            System.out.println(
                "Book: " + borrowed.getBook().getTitle() +
                ", Due Date: " + borrowed.getDueDate()
            );
        }

        if (borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books found.");
        }
    }

    // List overdue books
    public void listOverdueBooks() {
        LocalDate today = LocalDate.now();
        boolean found = false;

        System.out.println("\nOverdue Books:");

        for (Member member : members) {
            for (Member.BorrowedBook borrowed :
                    member.getBorrowedBooks()) {

                if (borrowed.getDueDate().isBefore(today)) {
                    System.out.println(
                        "Book: " + borrowed.getBook().getTitle() +
                        ", Member: " + member.getName() +
                        ", Due Date: " + borrowed.getDueDate()
                    );
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No overdue books found.");
        }
    }

    // Convert fields into CSV format
    private String createCsvLine(String... fields) {
        StringBuilder line = new StringBuilder();

        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                line.append(",");
            }

            String value = fields[i] == null ? "" : fields[i];

            // Keep each record on one line
            value = value.replace("\r", " ")
                         .replace("\n", " ");

            if (value.contains(",") || value.contains("\"")) {
                value = "\"" + value.replace("\"", "\"\"") + "\"";
            }

            line.append(value);
        }

        return line.toString();
    }

    // Read CSV fields, including commas inside quoted values
    private String[] parseCsvLine(String line) {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {
                    value.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (ch == ',' && !insideQuotes) {
                fields.add(value.toString());
                value.setLength(0);
            } else {
                value.append(ch);
            }
        }

        fields.add(value.toString());

        return fields.toArray(new String[0]);
    }

    // Save data to CSV files
    public void saveData() {
        try (
            BufferedWriter bookWriter =
                new BufferedWriter(new FileWriter("books.csv"));

            BufferedWriter memberWriter =
                new BufferedWriter(new FileWriter("members.csv"))
        ) {

            for (Book book : books.values()) {
                bookWriter.write(createCsvLine(
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    String.valueOf(book.isAvailable())
                ));
                bookWriter.newLine();
            }

            for (Member member : members) {
                for (Member.BorrowedBook borrowed :
                        member.getBorrowedBooks()) {

                    memberWriter.write(createCsvLine(
                        member.getId(),
                        member.getName(),
                        borrowed.getBook().getIsbn(),
                        borrowed.getIssueDate().toString(),
                        borrowed.getDueDate().toString()
                    ));
                    memberWriter.newLine();
                }

                if (member.getBorrowedBooks().isEmpty()) {
                    memberWriter.write(createCsvLine(
                        member.getId(),
                        member.getName(),
                        "",
                        "",
                        ""
                    ));
                    memberWriter.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Error saving data: " + e.getMessage()
            );
        }
    }

    // Load data from CSV files
    private void loadData() {
        File bookFile = new File("books.csv");
        File memberFile = new File("members.csv");

        // Load books first
        if (bookFile.exists()) {
            try (BufferedReader reader =
                    new BufferedReader(new FileReader(bookFile))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    try {
                        String[] data = parseCsvLine(line);

                        if (data.length == 4) {
                            Book book = new Book(
                                data[0], data[1], data[2]
                            );

                            book.setAvailable(
                                Boolean.parseBoolean(data[3])
                            );

                            books.put(data[0], book);
                        }
                    } catch (RuntimeException e) {
                        System.out.println(
                            "Skipping invalid book record."
                        );
                    }
                }

            } catch (IOException e) {
                System.out.println(
                    "Error loading books: " + e.getMessage()
                );
            }
        }

        // Load members and their borrowed books
        if (memberFile.exists()) {
            try (BufferedReader reader =
                    new BufferedReader(new FileReader(memberFile))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    try {
                        String[] data = parseCsvLine(line);

                        if (data.length < 5) {
                            continue;
                        }

                        Member member = findMember(data[0]);

                        if (member == null) {
                            member = new Member(data[0], data[1]);
                            members.add(member);
                        }

                        if (!data[2].isEmpty()) {
                            Book book = books.get(data[2]);

                            if (book != null) {
                                boolean alreadyBorrowed = false;

                                for (Member.BorrowedBook existing :
                                        member.getBorrowedBooks()) {
                                    if (existing.getBook().getIsbn()
                                            .equals(data[2])) {
                                        alreadyBorrowed = true;
                                        break;
                                    }
                                }

                                if (!alreadyBorrowed) {
                                    Member.BorrowedBook borrowed =
                                        new Member.BorrowedBook(
                                            book,
                                            LocalDate.parse(data[3]),
                                            LocalDate.parse(data[4])
                                        );

                                    member.getBorrowedBooks().add(borrowed);
                                    book.setAvailable(false);
                                }
                            }
                        }

                    } catch (RuntimeException e) {
                        System.out.println(
                            "Skipping invalid member record."
                        );
                    }
                }

            } catch (IOException e) {
                System.out.println(
                    "Error loading members: " + e.getMessage()
                );
            }
        }
    }
}
