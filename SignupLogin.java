/*Exercise: User Signup and Login System (Java)
Create a Java program that performs the following tasks:
Create a Signup screen that allows n users to register.

> Accept the following details:
Username , Password (input should be hidden/invisible using Console.readPassword()).
> Encrypt the password before storing it.

Create a Login screen.
> Accept the username and password (password should again be hidden).
> Encrypt the entered password (or decrypt the stored password, based on your implementation) and validate the credentials.

> If both the username and password match, display: Login Successful
> Otherwise, display: Invalid Username or Password

Requirements:

Use arrays to store user details.
Do not store passwords in plain text.
Implement simple password encryption and decryption logic.
Use loops and conditional statements for validation.
Allow login only after all users have completed the signup process.
=========================================
*/

import java.io.Console;
import java.util.Scanner;

public class SignupLogin {

    // Simple Encryption Method (Shift each character by +3)
    public static String encrypt(String password) {
        StringBuilder encrypted = new StringBuilder();

        for (int i = 0; i < password.length(); i++) {
            encrypted.append((char)(password.charAt(i) + 3));
        }

        return encrypted.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Console console = System.console();

        if (console == null) {
            System.out.println("Console not available.");
            System.out.println("Run this program in Command Prompt or Terminal.");
            return;
        }

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] usernames = new String[n];
        String[] passwords = new String[n];

        // ---------------- Signup ----------------

        System.out.println("\n===== SIGNUP =====");

        for (int i = 0; i < n; i++) {

            System.out.print("Enter Username: ");
            usernames[i] = sc.nextLine();

            char[] pwd = console.readPassword("Enter Password: ");
            String password = new String(pwd);

            passwords[i] = encrypt(password);

            System.out.println("User Registered Successfully.\n");
        }

        // ---------------- Login ----------------

        System.out.println("===== LOGIN =====");

        System.out.print("Username: ");
        String loginUser = sc.nextLine();

        char[] loginPwd = console.readPassword("Password: ");
        String loginPassword = new String(loginPwd);

        String encryptedPassword = encrypt(loginPassword);

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (usernames[i].equals(loginUser)
                    && passwords[i].equals(encryptedPassword)) {

                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("\nLogin Successful");
        } else {
            System.out.println("\nInvalid Username or Password");
        }

        sc.close();
    }
}