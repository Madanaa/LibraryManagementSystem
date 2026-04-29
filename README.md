# Library Management System

A simple Library Management System implemented in Java, demonstrating Object-Oriented Programming (OOP) concepts, SOLID principles, and design patterns.

## Features

### Book Management
- Manage books with attributes: Title, Author, ISBN, Publication Year, and Availability status.
- Add and remove books from specific library branches.
- Search for books dynamically across all branches using Title, Author, or ISBN (Strategy Pattern).

### Patron Management
- Manage library patrons with ID, Name, and Email.
- Track currently borrowed books and complete borrowing history.

### Lending Process
- Checkout and return functionality.
- Tracks inventory separating available and borrowed books per branch.

### Reservation System
- Patrons can reserve a book when it's currently checked out.
- When the book is returned, the next patron in the reservation queue is automatically notified.

### Multi-branch Support
- System supports multiple library branches (`Branch`).
- Books can be assigned to specific branches.
- Transfer books seamlessly between branches.

## Design Patterns Used
1. **Strategy Pattern:** Used for searching books. The `SearchStrategy` interface allows dynamically changing the search algorithm (by Title, Author, or ISBN) at runtime.
2. **Observer Pattern:** Used to notify observers when a book is returned and becomes available again. The `Library` acts as the `Subject` and notifies registered `Observer`s. `Patron` implements the `Observer` interface to be notified when their reserved book becomes available.

## SOLID Principles Applied
- **Single Responsibility Principle (SRP):** Each class has a single responsibility. For example, `Book` only holds book data, `Patron` holds patron data, and `Library` manages overall operations like transfers and routing to branches.
- **Open/Closed Principle (OCP):** The system is open for extension but closed for modification. New search strategies can be added by implementing the `SearchStrategy` interface without changing existing code.
- **Liskov Substitution Principle (LSP):** Different search strategies can substitute the base `SearchStrategy` interface seamlessly.
- **Interface Segregation Principle (ISP):** Interfaces like `Subject` and `Observer` are small and focused.
- **Dependency Inversion Principle (DIP):** The `Library` class depends on the `SearchStrategy` abstraction, not concrete implementations.

## Class Diagram

```mermaid
classDiagram
    class Branch {
        -String name
        -List~Book~ inventory
        +getName() String
        +getInventory() List~Book~
        +addBook(Book)
        +removeBook(Book)
    }

    class Book {
        -String title
        -String author
        -String isbn
        -int publicationYear
        -boolean isAvailable
        -Queue~Patron~ reservationQueue
        +getTitle() String
        +getAuthor() String
        +getIsbn() String
        +getPublicationYear() int
        +isAvailable() boolean
        +setAvailable(boolean)
        +addReservation(Patron)
        +getNextReservation() Patron
        +hasReservations() boolean
    }

    class Patron {
        -String id
        -String name
        -String email
        -List~Book~ borrowingHistory
        -List~Book~ currentlyBorrowedBooks
        +borrowBook(Book)
        +returnBook(Book)
        +getBorrowingHistory() List~Book~
        +getCurrentlyBorrowedBooks() List~Book~
        +update(Book)
    }

    class Library {
        -List~Branch~ branches
        -List~Patron~ patrons
        -SearchStrategy searchStrategy
        -List~Observer~ observers
        +addBranch(Branch)
        +addBookToBranch(Branch, Book)
        +removeBookFromBranch(Branch, Book)
        +transferBook(Branch, Branch, Book)
        +addPatron(Patron)
        +setSearchStrategy(SearchStrategy)
        +searchBooks(String query) List~Book~
        +checkoutBook(Patron, Book)
        +returnBook(Patron, Book)
        +reserveBook(Patron, Book)
        +getAvailableBooks(Branch) List~Book~
        +getBorrowedBooks(Branch) List~Book~
        +registerObserver(Observer)
        +removeObserver(Observer)
        +notifyObservers()
    }

    class SearchStrategy {
        <<interface>>
        +search(List~Book~, String) List~Book~
    }

    class TitleSearchStrategy {
        +search(List~Book~, String) List~Book~
    }

    class AuthorSearchStrategy {
        +search(List~Book~, String) List~Book~
    }

    class IsbnSearchStrategy {
        +search(List~Book~, String) List~Book~
    }

    class Subject {
        <<interface>>
        +registerObserver(Observer)
        +removeObserver(Observer)
        +notifyObservers()
    }

    class Observer {
        <<interface>>
        +update(Book)
    }

    Library ..|> Subject
    Library --> Branch
    Library --> SearchStrategy
    Library --> Book
    Library --> Patron
    Branch --> Book
    SearchStrategy <|.. TitleSearchStrategy
    SearchStrategy <|.. AuthorSearchStrategy
    SearchStrategy <|.. IsbnSearchStrategy
    Patron ..|> Observer
    Patron --> Book
```
