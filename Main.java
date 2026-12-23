
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List All Books (Sorted by Title)");
            System.out.println("7. List Overdue Books");
            System.out.println("8. List Borrowed Books (Sorted by Due Date)");
            System.out.println("9. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(isbn, title, author));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    library.addMember(new Member(id, name));
                    break;

                case 3:
                    System.out.print("Enter title or author to search: ");
                    String keyword = sc.nextLine();

                    library.searchBook(keyword);
                    break;

                case 4:
                    System.out.print("Enter ISBN: ");
                    String issueIsbn = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    String issueMember = sc.nextLine();

                    library.issueBook(issueIsbn, issueMember);
                    break;

                case 5:
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    String returnMember = sc.nextLine();

                    library.returnBook(returnIsbn, returnMember);
                    break;

                case 6:
                    library.listBooks();
                    break;

                case 7:
                    library.listOverdueBooks();
                    break;

                case 8:
                    library.listBorrowedBooksSortedByDueDate();
                    break;

                case 9:
                    library.saveData();
                    System.out.println("Data saved successfully!");
                    System.out.println("Thank you for using the Library System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
