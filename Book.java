

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private int quantity;
    private boolean available;

   
    public Book(int bookId, String title, String author, String category, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
        this.available = (quantity > 0);
    }

  
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.available = (quantity > 0);
    }


    @Override
    public String toString() {
        return "Book ID      : " + bookId +
                "\nTitle        : " + title +
                "\nAuthor       : " + author +
                "\nCategory     : " + category +
                "\nQuantity     : " + quantity +
                "\nAvailable    : " + (available ? "Yes" : "No");
    }
}