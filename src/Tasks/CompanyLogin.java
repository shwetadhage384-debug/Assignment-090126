package Tasks;

import java.util.Scanner;

public class CompanyLogin {
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);
        final int correctPassword = 1234;
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3) {
            System.out.print("Enter password: ");
            int input = sc.nextInt();
            attempts++;

            if (input == correctPassword) {
                System.out.println("LOGIN SUCCESSFUL");
                loggedIn = true;
                break;  // Exit loop after successful login
            } 
            else {
                System.out.println("Incorrect password. Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("ACCOUNT LOCKED");
        }

        sc.close();
    }
}
