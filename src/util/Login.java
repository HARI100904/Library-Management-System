package util;
import java.util.Scanner;

public class Login {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";
    public static boolean login(Scanner sc){
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();
        return USERNAME.equals(username) && PASSWORD.equals(password);
    }
}
