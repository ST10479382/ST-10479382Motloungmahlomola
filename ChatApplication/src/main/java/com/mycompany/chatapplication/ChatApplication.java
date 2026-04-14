package com.mycompany.chatapplication;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class ChatApplication {

    // Stored user data
    private String storedFirstName;
    private String storedLastName;
    private String storedUsername;
    private String storedPassword;
    private String storedCellPhone;

    // Check username - must contain '_' AND be <= 5 characters
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Password verification - 8+ chars, one capital, one number, one special
    public boolean checkPasswordComplexity(String password) {
        return password.matches("(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,}$");
    }

    // Cell phone number verification - format +27 followed by 9 digits (first digit 1-9)
    public boolean checkCellPhoneNumber(String cellPhone) {
        return cellPhone.matches("\\+27[1-9][0-9]{8}$");
    }

    // REGISTER USER METHOD
    public String registerUser(String firstName, String lastName, String username, String password, String cellPhone) {
        // Check username
        if (!checkUserName(username)) {
            return "Username is incorrectly formatted. Must contain '_' and be 5 characters or less.";
        }
        
        // Check password complexity
        if (!checkPasswordComplexity(password)) {
            return "Password is incorrectly formatted. Must be 8+ characters with one capital, one number, and one special character.";
        }
        
        // Check cell phone number
        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number is incorrectly formatted. Must start with +27 followed by 9 digits.";
        }
        
        // Save all details if all correct
        storedFirstName = firstName;
        storedLastName = lastName;
        storedUsername = username;
        storedPassword = password;
        storedCellPhone = cellPhone;
        
        return "User registered successfully!";
    }

    // Login user - returns true if username and password match stored ones
    public boolean loginUser(String username, String password) {
        if (storedUsername == null) return false;
        return storedUsername.equals(username) && storedPassword.equals(password);
    }

    // Return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + storedFirstName + " " + storedLastName + ", it's great to see you.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ChatApplication app = new ChatApplication();

        // REGISTRATION
        System.out.println("====== REGISTRATION ====");

        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter your username (must contain '_' and be <= 5 characters): ");
        String username = input.nextLine();

        System.out.print("Enter your password (8+ chars, one capital, one number, one special): ");
        String password = input.nextLine();

        System.out.print("Enter your SA cell phone number (format +27XXXXXXXXX): ");
        String cellPhone = input.nextLine();

        // Attempt registration
        String regResult = app.registerUser(firstName, lastName, username, password, cellPhone);
        System.out.println(regResult);

        // If registration failed, stop the program
        if (!regResult.equals("User registered successfully!")) {
            System.out.println("Registration failed. Please try again.");
            input.close();
            return;
        }

        System.out.println("Registration successful. You can now log in.");

        // LOGIN
        System.out.println("=== LOGIN ===");
        System.out.print("Enter your username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter your password: ");
        String loginPassword = input.nextLine();

        // Check login and display the correct message
        String loginStatus = app.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);

        input.close();
    }
}