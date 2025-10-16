/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementout;

/**
 *
 * @author Karm
 */
public class LibraryManagementOut {

    public static void main(String[] args) {
        import java.io.*;
import java.util.*;

// ===== Book Class =====
class Book implements Serializable {
    private String id;
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrowBook() { isBorrowed = true; }
    public void returnBook() { isBorrowed = false; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + (isBorrowed ? "Borrowed" : "Available");
    }
}

// ===== Library Class =====
class Library {
    private ArrayList<Book> books;
    private final String FILE_NAME = "library.txt";

    public Library() {
        books = new ArrayList<>();
        loadBooks();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("✅ Book added successfully!");
    }

    // View all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("❌ No books in library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    // Search book by title
    public void searchBook(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("✅ Found: " + b);
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("❌ Book not found!");
    }

    // Borrow book by ID
    public void borrowBook(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                if (b.isBorrowed()) {
                    System.out.println("❌ Book is already borrowed!");
                } else {
                    b.borrowBook();
                    saveBooks();
                    System.out.println("✅ You borrowed: " + b.getTitle());
                }
                return;
            }
        }
        System.out.println("❌ Book ID not found!");
    }

    // Return book by ID
    public void returnBook(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                if (!b.isBorrowed()) {
                    System.out.println("❌ Book was not borrowed!");
                } else {
                    b.returnBook();
                    saveBooks();
                    System.out.println("✅ You returned: " + b.getTitle());
                }
                return;
            }
        }
        System.out.println("❌ Book ID not found!");
    }

    // Save to file
    private void saveBooks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving books: " + e.getMessage());
        }
    }

    // Load from file
    private void loadBooks() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            books = (ArrayList<Book>) ois.readObject();
        } catch (Exception e) {
            books = new ArrayList<>(); // if file not found or corrupted
        }
    }
}

// ===== Main Class =====
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Title to search: ");
                    String searchTitle = sc.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    System.out.print("Enter Book ID to borrow: ");
                    String borrowId = sc.nextLine();
                    library.borrowBook(borrowId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    String returnId = sc.nextLine();
                    library.returnBook(returnId);
                    break;

                case 6:
                    System.out.println("👋 Exiting... Data saved successfully!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

    }
}
