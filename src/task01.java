import java.util.TreeSet;

class LibraryManager {

    private TreeSet<String> books = new TreeSet<>();

    // Add a new book
    public void addBook(String title) {
        if (books.add(title)) {
            System.out.println("Book added: " + title);
        } else {
            System.out.println("Book already exists: " + title);
        }
    }

    // Remove a book
    public void removeBook(String title) {
        if (books.remove(title)) {
            System.out.println("Book removed: " + title);
        } else {
            System.out.println("Book not found: " + title);
        }
    }

    // Check availability
    public boolean isBookAvailable(String title) {
        return books.contains(title);
    }

    // Display all books
    public void displayAllBooks() {
        System.out.println("\nLibrary Books:");
        for (String book : books) {
            System.out.println(book);
        }
    }

    // Find books starting with a specific letter
    public void findBooksByStartingLetter(char letter) {
        System.out.println("\nBooks starting with '" + letter + "':");

        boolean found = false;

        for (String book : books) {
            if (book.toLowerCase().startsWith(
                    String.valueOf(letter).toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found.");
        }
    }
}

public class task01 {

    public static void main(String[] args) {

        LibraryManager library = new LibraryManager();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("A Tale of Two Cities");
        library.addBook("Harry Potter"); // Duplicate

        library.displayAllBooks();

        System.out.println("\nIs 'The Hobbit' available? "
                + library.isBookAvailable("The Hobbit"));

        library.findBooksByStartingLetter('H');

        library.removeBook("The Hobbit");

        library.displayAllBooks();
    }
}