package com.Elevatelabs.Task2;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }

    public void addUser(User user) { users.add(user); }

    // Find a book by its ID
    public Book getBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    // Issue a book to a user
    public void issueBook(int bookId, int userId) {
        Book book = getBookById(bookId);
        if (book != null && !book.isIssued()) {
            book.issueBook();
            System.out.println("Book '" + book.getTitle() + "' issued to user " + userId);
        } else {
            System.out.println("Book not available.");
        }
    }

    // Return a book
    public void returnBook(int bookId) {
        Book book = getBookById(bookId);
        if (book != null && book.isIssued()) {
            book.returnBook();
            System.out.println("Book '" + book.getTitle() + "' returned.");
        } else {
            System.out.println("Book not found or not issued.");
        }
    }
}
