package com.library.model;

import com.library.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class Patron implements Observer {
    private String id;
    private String name;
    private String email;
    private List<Book> borrowingHistory;
    private List<Book> currentlyBorrowedBooks;

    public Patron(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowingHistory = new ArrayList<>();
        this.currentlyBorrowedBooks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Book> getBorrowingHistory() {
        return borrowingHistory;
    }

    public List<Book> getCurrentlyBorrowedBooks() {
        return currentlyBorrowedBooks;
    }

    public void borrowBook(Book book) {
        currentlyBorrowedBooks.add(book);
        borrowingHistory.add(book);
    }

    public void returnBook(Book book) {
        currentlyBorrowedBooks.remove(book);
    }

    @Override
    public void update(Book book) {
        System.out.println("Notification for " + this.name + ": The reserved book '" + book.getTitle() + "' is now available.");
    }

    @Override
    public String toString() {
        return "Patron{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
