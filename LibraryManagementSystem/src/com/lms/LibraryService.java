
package com.lms;

import java.util.LinkedHashMap;

public class LibraryService {

    LinkedHashMap<Integer, Book> books;

    public LibraryService() {

        books = new LinkedHashMap<>();

    }

    // Add New Book
    public void addBook(int book_id, String book_name, String author) {

        if (books.containsKey(book_id)) {

            System.out.println("Book ID already exists......");

        } else {

            Book book = new Book(book_id, book_name, author);

            books.put(book_id, book);

            System.out.println("Book added successfully......");

        }

    }

    // Display All Books
    public void displayBooks() {

        if (books.isEmpty()) {

            System.out.println("No books available......");

        } else {

            for (Book book : books.values()) {

                System.out.println(book);

            }

        }

    }

    // Search Book By ID
    public void searchBook(int book_id) {

        if (books.containsKey(book_id)) {

            Book book = books.get(book_id);

            System.out.println("Book found successfully......");

            System.out.println(book);

        } else {

            try {

                throw new InvalidBookException();

            } catch (InvalidBookException e) {

                System.out.println("Invalid book ID......");

            }

        }

    }

    // Issue Book
    public void issueBook(int book_id) {

        if (books.containsKey(book_id)) {

            Book book = books.get(book_id);

            if (!book.isIssued()) {

                book.setIssued(true);

                System.out.println("Book issued successfully......");

            } else {

                System.out.println("Book is already issued......");

            }

        } else {

            try {

                throw new InvalidBookException();

            } catch (InvalidBookException e) {

                System.out.println("Invalid book ID......");

            }

        }

    }

    // Return Book
    public void returnBook(int book_id) {

        if (books.containsKey(book_id)) {

            Book book = books.get(book_id);

            if (book.isIssued()) {

                book.setIssued(false);

                System.out.println("Book returned successfully......");

            } else {

                System.out.println("Book is not issued......");

            }

        } else {

            try {

                throw new InvalidBookException();

            } catch (InvalidBookException e) {

                System.out.println("Invalid book ID......");

            }

        }

    }

    // Delete Book
    public void deleteBook(int book_id) {

        if (books.containsKey(book_id)) {

            Book book = books.get(book_id);

            if (book.isIssued()) {

                System.out.println("Return the book before deleting......");

            } else {

                books.remove(book_id);

                System.out.println("Book deleted successfully......");

            }

        } else {

            try {

                throw new InvalidBookException();

            } catch (InvalidBookException e) {

                System.out.println("Invalid book ID......");

            }

        }

    }

}

