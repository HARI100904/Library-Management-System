package model;

import java.time.LocalDate;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean issued;
    private LocalDate issueDate;

    public Book(int bookId,String title,String author){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issueDate = null;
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

    public boolean isIssued() {
        return issued;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    @Override
    public String toString() {
        return "ID: " + bookId +
                " | Title: " + title +
                " | Author: " + author +
                " | Status: " + (issued ? "Issued" : "Available") +
                " | Issue Date: " + issueDate;
    }
}
