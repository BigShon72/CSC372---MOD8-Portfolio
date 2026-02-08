import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> mainInventory;      // Books available in library
    private ArrayList<Book> borrowedInventory;  // Books currently borrowed

    // Constructor
    public Inventory() {
        mainInventory = new ArrayList<>();
        borrowedInventory = new ArrayList<>();
    }

    // Add a new book to the main inventory
    public String addBook(Book book) {
        try {
            mainInventory.add(book);
            return "Book added";
        } catch (Exception e) {
            return "Failed to add book: " + e.getMessage();
        }
    }

    // Borrow a book by ID
    public String borrowBook(int id) {
        try {
            for (Book b : mainInventory) {
                if (b.getId() == id) {
                    borrowedInventory.add(b);
                    mainInventory.remove(b);
                    return "Book borrowed";
                }
            }
            return "Book not found";
        } catch (Exception e) {
            return "Failed to borrow book: " + e.getMessage();
        }
    }

    // Return a book by ID
    public String returnBook(int id) {
        try {
            for (Book b : borrowedInventory) {
                if (b.getId() == id) {
                    mainInventory.add(b);
                    borrowedInventory.remove(b);
                    return "Returned successful";
                }
            }
            return "No book found with the given ID";
        } catch (Exception e) {
            return "Failed to return book: " + e.getMessage();
        }
    }

    // Print all books in main inventory
    public void printAll() {
        try {
            if (mainInventory.isEmpty()) {
                System.out.println("No books available in inventory.");
                return;
            }

            for (Book b : mainInventory) {
                b.printBookInfo();
                System.out.println("----------------------");
            }
        } catch (Exception e) {
            System.out.println("Failed to print inventory: " + e.getMessage());
        }
    }

    // Search for books by title (case-insensitive, partial match allowed)
    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> results = new ArrayList<>();

        try {
            for (Book b : mainInventory) {
                if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                    results.add(b);
                }
            }
        } catch (Exception e) {
            System.out.println("Search failed: " + e.getMessage());
        }

        return results;
    }

    // Helper: count of available books
    public int getMainInventoryCount() {
        return mainInventory.size();
    }

    // Helper: count of borrowed books
    public int getBorrowedCount() {
        return borrowedInventory.size();
    }
}
