import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Load books from file
        ArrayList<Book> loadedBooks = FileManager.loadBooks();
        library.setBooks(loadedBooks);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Display All Books");
            System.out.println("6. Update Book");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Save & Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    Book book = new Book(id, title, author, category, quantity);

                    if (library.addBook(book))
                        System.out.println("Book Added Successfully.");
                    else
                        System.out.println("Book ID already exists.");

                    break;

                case 2:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (library.removeBook(id))
                        System.out.println("Book Removed.");
                    else
                        System.out.println("Book Not Found.");

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    Book b = library.findBookById(id);

                    if (b != null)
                        System.out.println("\n" + b);
                    else
                        System.out.println("Book Not Found.");

                    break;

                case 4:

                    System.out.print("Enter Title: ");
                    title = sc.nextLine();

                    ArrayList<Book> list = library.searchByTitle(title);

                    if (list.isEmpty()) {
                        System.out.println("No Books Found.");
                    } else {
                        for (Book bk : list) {
                            System.out.println("-------------------------");
                            System.out.println(bk);
                        }
                    }

                    break;

                case 5:

                    library.displayBooks();
                    break;

                case 6:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    title = sc.nextLine();

                    System.out.print("New Author: ");
                    author = sc.nextLine();

                    System.out.print("New Category: ");
                    category = sc.nextLine();

                    System.out.print("New Quantity: ");
                    quantity = sc.nextInt();

                    if (library.updateBook(id, title, author, category, quantity))
                        System.out.println("Book Updated.");
                    else
                        System.out.println("Book Not Found.");

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (library.issueBook(id))
                        System.out.println("Book Issued.");
                    else
                        System.out.println("Book Not Available.");

                    break;

                case 8:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (library.returnBook(id))
                        System.out.println("Book Returned.");
                    else
                        System.out.println("Book Not Found.");

                    break;

                case 9:

                    FileManager.saveBooks(library.getBooks());
                    System.out.println("Data Saved Successfully.");
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 9);

        sc.close();
    }
}