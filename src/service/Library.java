package service;

import model.Book;
import java.time.temporal.ChronoUnit;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private final String FILE_NAME = "books.txt";

    public Library() {
        loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book Added Successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void searchById(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                System.out.println(book);
                return;
            }
        }
        System.out.println("Book Not Found");
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void issueBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                if (book.isIssued()) {
                    System.out.println("Book Already Issued.");
                    return;
                }
                book.setIssued(true);
                book.setIssueDate(LocalDate.now());
                saveBooks();
                System.out.println("Book Issued Successfully.");
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    public void returnBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                if (!book.isIssued()) {
                    System.out.println("Book Was Not Issued.");
                    return;
                }
                LocalDate returnDate = LocalDate.now();
                long days = ChronoUnit.DAYS.between(book.getIssueDate(), returnDate);
                double fine = 0;
                if (days > 7) {
                    fine = (days - 7) * 10;
                }
                book.setIssued(false);
                book.setIssueDate(null);
                saveBooks();
                System.out.println("Book Returned Successfully.");
                System.out.println("Days used: " + days);
                System.out.println("Fine: ₹" + fine);
                return;
            }
        }
        System.out.println("Book Not Found.");
    }
    public void deleteBook(int id){
        for(Book book : books){
            if(book.getBookId() == id){
                books.remove(book);
                saveBooks();
                System.out.println("Book Deleted Successfully.");
                return;
            }
        }
        System.out.println("Book Not Found");
    }
    private void saveBooks(){
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))){
            for(Book book : books){
                pw.println(book.getBookId() + "," +
                        book.getTitle() + "," +
                        book.getAuthor() + "," +
                        book.isIssued() + "," +
                        book.getIssueDate());
            }
        }
        catch (Exception e){
            System.out.println("Error Saving File");
        }
    }
    private void loadBooks(){
        File file = new File(FILE_NAME);
        if(!file.exists()){
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                Book book = new Book(Integer.parseInt(data[0]),
                        data[1],
                        data[2]
                );
                book.setIssued(Boolean.parseBoolean(data[3]));
                if(!data[4].equals("null")){
                    book.setIssueDate(LocalDate.parse(data[4]));
                }
                books.add(book);
            }
        }
        catch (Exception e){
            System.out.println("Error Loading File.");
        }
    }
}