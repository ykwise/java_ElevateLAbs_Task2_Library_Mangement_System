package com.Elevatelabs.Task2;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add some books and users
        library.addBook(new Book(1, "Math Fundamentals", "A. Smith"));
        library.addBook(new Book(2, "History 101", "B. Jones"));
        library.addUser(new User(100, "Alice"));
        library.addUser(new User(101, "Bob"));

        // Issue a book
        library.issueBook(1, 100);

        // Try to issue the same book again
        library.issueBook(1, 101);

        // Return the book
        library.returnBook(1);

        // Try to return a book that’s already free
        library.returnBook(1);
    }
}

