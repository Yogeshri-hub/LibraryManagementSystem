import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;
    String issuedTo; // student name

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedTo = "";
    }

    public void display() {
        System.out.println("ID: " + id + ", Title: " + title + ", Author: " + author +
                ", Issued: " + (isIssued ? "Yes, to " + issuedTo : "No"));
    }
}

public class LibraryManagementSystem {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    private static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    private static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book b : books) {
            b.display();
        }
    }

    private static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    System.out.print("Enter Student Name: ");
                    String student = sc.nextLine();
                    b.isIssued = true;
                    b.issuedTo = student;
                    System.out.println("✅ Book issued to " + student);
                } else {
                    System.out.println("❌ Book already issued to " + b.issuedTo);
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }

    private static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    System.out.println("✅ Book returned from " + b.issuedTo);
                    b.isIssued = false;
                    b.issuedTo = "";
                } else {
                    System.out.println("❌ This book was not issued.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }
}
