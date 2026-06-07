import model.Book;
import service.Library;
import util.Login;

import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== ADMIN LOGIN =====");
        if(!Login.login(sc)){
            System.out.println("Invalid Credentials.");
            return;
        }
        System.out.println("Login Successful!");
        Library library = new Library();
        while (true){
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.Search By ID");
            System.out.println("4.Search By Title");
            System.out.println("5.Search By Author");
            System.out.println("6.Issue Book");
            System.out.println("7.Return Book");
            System.out.println("8.Delete Book");
            System.out.println("9.Exit");
            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Book ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 2:
                    library.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    library.searchById(Integer.parseInt(sc.nextLine()));
                    break;
                case 4:
                    System.out.print("Enter Title: ");
                    library.searchByTitle(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Enter Author: ");
                    library.searchByAuthor(sc.nextLine());
                    break;
                case 6:
                    System.out.print("Enter Book ID: ");
                    library.issueBook(Integer.parseInt(sc.nextLine()));
                    break;
                case 7:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(Integer.parseInt(sc.nextLine()));
                    break;
                case 8:
                    System.out.print("Enter Book ID: ");
                    library.deleteBook(Integer.parseInt(sc.nextLine()));
                    break;
                case 9:
                    System.out.println("Thank You!");
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}