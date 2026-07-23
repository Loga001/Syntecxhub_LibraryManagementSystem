import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public boolean addBook(Book book) {
        if (findBookById(book.getBookId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    // Remove Book
    public boolean removeBook(int id) {
        Book book = findBookById(id);

        if (book != null) {
            books.remove(book);
            return true;
        }
        return false;
    }

    // Search by ID
    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }
        return null;
    }

    // Search by Title
    public ArrayList<Book> searchByTitle(String title) {

        ArrayList<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    // Display All Books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("\nNo books available.");
            return;
        }

        for (Book book : books) {
            System.out.println("-------------------------------");
            System.out.println(book);
        }
    }

    // Issue Book
    public boolean issueBook(int id) {

        Book book = findBookById(id);

        if (book == null)
            return false;

        if (book.getQuantity() <= 0)
            return false;

        book.setQuantity(book.getQuantity() - 1);

        return true;
    }

    // Return Book
    public boolean returnBook(int id) {

        Book book = findBookById(id);

        if (book == null)
            return false;

        book.setQuantity(book.getQuantity() + 1);

        return true;
    }

    // Update Book
    public boolean updateBook(int id, String title, String author, String category, int quantity) {

        Book book = findBookById(id);

        if (book == null)
            return false;

        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setQuantity(quantity);

        return true;
    }

    // Getter
    public ArrayList<Book> getBooks() {
        return books;
    }

    // Setter
    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }
}