package com.library.service;

import com.library.model.Book;
import com.library.model.Branch;
import com.library.model.Patron;
import com.library.observer.Observer;
import com.library.observer.Subject;
import com.library.search.SearchStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Library implements Subject {
    private static final Logger logger = Logger.getLogger(Library.class.getName());

    private List<Branch> branches;
    private List<Patron> patrons;
    private SearchStrategy searchStrategy;
    private List<Observer> observers;
    private Book recentlyAvailableBook;

    public Library() {
        this.branches = new ArrayList<>();
        this.patrons = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void addBranch(Branch branch) {
        branches.add(branch);
        logger.info("Added branch: " + branch.getName());
    }

    public void addBookToBranch(Branch branch, Book book) {
        if (branches.contains(branch)) {
            branch.addBook(book);
            logger.info("Added book: " + book.getTitle() + " to branch: " + branch.getName());
        } else {
            logger.warning("Branch not found: " + branch.getName());
        }
    }

    public void removeBookFromBranch(Branch branch, Book book) {
        if (branches.contains(branch)) {
            branch.removeBook(book);
            logger.info("Removed book: " + book.getTitle() + " from branch: " + branch.getName());
        } else {
            logger.warning("Branch not found: " + branch.getName());
        }
    }

    public void transferBook(Branch fromBranch, Branch toBranch, Book book) {
        if (branches.contains(fromBranch) && branches.contains(toBranch) && fromBranch.getInventory().contains(book)) {
            fromBranch.removeBook(book);
            toBranch.addBook(book);
            logger.info("Transferred book: " + book.getTitle() + " from " + fromBranch.getName() + " to " + toBranch.getName());
        } else {
            logger.warning("Cannot transfer book. Verify branches and book availability.");
        }
    }

    public void addPatron(Patron patron) {
        patrons.add(patron);
        logger.info("Added patron: " + patron.getName());
    }

    public void removePatron(Patron patron) {
        patrons.remove(patron);
        logger.info("Removed patron: " + patron.getName());
    }

    public void setSearchStrategy(SearchStrategy searchStrategy) {
        this.searchStrategy = searchStrategy;
    }

    public List<Book> searchBooks(String query) {
        if (searchStrategy == null) {
            logger.warning("Search strategy not set.");
            return new ArrayList<>();
        }
        List<Book> allBooks = new ArrayList<>();
        for (Branch branch : branches) {
            allBooks.addAll(branch.getInventory());
        }
        return searchStrategy.search(allBooks, query);
    }

    public void checkoutBook(Patron patron, Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            patron.borrowBook(book);
            logger.info("Patron " + patron.getName() + " checked out book: " + book.getTitle());
        } else {
            logger.warning("Book is not available: " + book.getTitle());
        }
    }

    public void returnBook(Patron patron, Book book) {
        if (!book.isAvailable()) {
            book.setAvailable(true);
            patron.returnBook(book);
            recentlyAvailableBook = book;
            notifyObservers(); // Notify general observers
            
            // Notify next reserved patron if any
            if (book.hasReservations()) {
                Patron nextPatron = book.getNextReservation();
                nextPatron.update(book);
            }
            
            logger.info("Patron " + patron.getName() + " returned book: " + book.getTitle());
        } else {
            logger.warning("Book was already available: " + book.getTitle());
        }
    }
    
    public void reserveBook(Patron patron, Book book) {
        if (!book.isAvailable()) {
            book.addReservation(patron);
            logger.info("Patron " + patron.getName() + " reserved book: " + book.getTitle());
        } else {
            logger.warning("Cannot reserve. Book is currently available: " + book.getTitle());
        }
    }

    public List<Book> getAvailableBooks(Branch branch) {
        List<Book> available = new ArrayList<>();
        if (branches.contains(branch)) {
            for (Book b : branch.getInventory()) {
                if (b.isAvailable()) {
                    available.add(b);
                }
            }
        }
        return available;
    }

    public List<Book> getBorrowedBooks(Branch branch) {
        List<Book> borrowed = new ArrayList<>();
        if (branches.contains(branch)) {
            for (Book b : branch.getInventory()) {
                if (!b.isAvailable()) {
                    borrowed.add(b);
                }
            }
        }
        return borrowed;
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(recentlyAvailableBook);
        }
    }
}
