import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        try {
                            System.out.print("Enter Book ID: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Enter Title: ");
                            String title = scanner.nextLine();

                            System.out.print("Enter Author: ");
                            String author = scanner.nextLine();

                            System.out.print("Enter ISBN: ");
                            String isbn = scanner.nextLine();

                            System.out.print("Enter Number of Pages: ");
                            int pages = scanner.nextInt();
                            scanner.nextLine();

                            Book newBook = new Book(id, title, author, isbn, pages);
                            System.out.println(inventory.addBook(newBook));
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Book not added.");
                            scanner.nextLine();
                        }
                        break;

                    case 2:
                        try {
                            System.out.print("Enter Book ID to Borrow: ");
                            int borrowId = scanner.nextInt();
                            scanner.nextLine();

                            String result = inventory.borrowBook(borrowId);
                            System.out.println(result);
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Borrowing failed.");
                            scanner.nextLine();
                        }
                        break;

                    case 3:
                        try {
                            System.out.print("Enter Book ID to Return: ");
                            int returnId = scanner.nextInt();
                            scanner.nextLine();

                            String result = inventory.returnBook(returnId);
                            System.out.println(result);
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Return failed.");
                            scanner.nextLine();
                        }
                        break;

                    case 4:
                        System.out.print("Enter Title to Search: ");
                        String searchTitle = scanner.nextLine();

                        ArrayList<Book> results = inventory.searchByTitle(searchTitle);

                        if (results.isEmpty()) {
                            System.out.println("No matching book found.");
                        } else {
                            System.out.println("Matching Books:");
                            for (Book b : results) {
                                b.printBookInfo();
                                System.out.println("----------------------");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Books in Main Inventory:");
                        inventory.printAll();
                        break;

                    case 6:
                        System.out.println("Exiting the program. Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please choose between 1–6.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1–6.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
