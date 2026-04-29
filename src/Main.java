import com.library.model.Book;
import com.library.model.Branch;
import com.library.model.Patron;
import com.library.service.Library;
import com.library.search.TitleSearchStrategy;

public class Main {
    public static void main(String[] args) {
        // Initialize Library
        Library library = new Library();

        // Create Branches
        Branch mainBranch = new Branch("Main Branch");
        Branch downtownBranch = new Branch("Downtown Branch");
        library.addBranch(mainBranch);
        library.addBranch(downtownBranch);

        // Create Books
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 1925);
        Book book2 = new Book("1984", "George Orwell", "9780451524935", 1949);
        Book book3 = new Book("To Kill a Mockingbird", "Harper Lee", "9780060935467", 1960);

        // Add Books to Branches
        library.addBookToBranch(mainBranch, book1);
        library.addBookToBranch(mainBranch, book2);
        library.addBookToBranch(downtownBranch, book3);

        // Create Patrons
        Patron patron1 = new Patron("P001", "Alice Smith", "alice@example.com");
        Patron patron2 = new Patron("P002", "Bob Jones", "bob@example.com");
        library.addPatron(patron1);
        library.addPatron(patron2);

        // Search for Books across all branches
        System.out.println("\n--- Search ---");
        System.out.println("Searching for books with title '1984':");
        library.setSearchStrategy(new TitleSearchStrategy());
        for (Book b : library.searchBooks("1984")) {
            System.out.println(b);
        }

        // Checkout Process
        System.out.println("\n--- Checkout ---");
        System.out.println("Checking out 'The Great Gatsby' to Alice:");
        library.checkoutBook(patron1, book1);

        // Reservation System
        System.out.println("\n--- Reservation System ---");
        System.out.println("Bob tries to reserve 'The Great Gatsby':");
        library.reserveBook(patron2, book1);

        // Book Transfer
        System.out.println("\n--- Book Transfer ---");
        System.out.println("Transferring '1984' from Main Branch to Downtown Branch:");
        library.transferBook(mainBranch, downtownBranch, book2);

        // Inventory Management
        System.out.println("\n--- Inventory Main Branch ---");
        System.out.println("Available Books:");
        for (Book b : library.getAvailableBooks(mainBranch)) {
            System.out.println(b);
        }

        System.out.println("\n--- Inventory Downtown Branch ---");
        System.out.println("Available Books:");
        for (Book b : library.getAvailableBooks(downtownBranch)) {
            System.out.println(b);
        }

        // Return Process
        System.out.println("\n--- Return Process ---");
        System.out.println("Alice returning 'The Great Gatsby':");
        library.returnBook(patron1, book1);
    }
}
