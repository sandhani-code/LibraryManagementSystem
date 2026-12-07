
package com.lms;

public class Book {

    private int bookId;

    private String bookName;

    private String author;

    private boolean issued;

    public Book() {

    }

    public Book(int bookId, String bookName, String author) {

        super();

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    @Override
    public String toString() {

        return "Book [bookId=" + bookId
                + ", bookName=" + bookName
                + ", author=" + author
                + ", status=" + (issued ? "Issued" : "Available") + "]";
    }

}

