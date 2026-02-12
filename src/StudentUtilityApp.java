import java.util.Scanner;

/**
 * Student Utility App - Week 1 Coding Task
 * A console-based menu-driven application demonstrating Java fundamentals
 *
 * @author oluwatobi-fasasi
 */
public class StudentUtilityApp {
    // Creating a Scanner object for user input
    // The Scanner class is used to get user input
    static Scanner scanner = new Scanner(System.in);

    /**
     * Main method - Entry point of the application
     * Displays menu and handles user choices in a loop
     */
    public static void main(String[] args) {
        boolean keepRunning = true;

        // Main application loop
        while (keepRunning) {
            int choice = displayMenu();

            // Handle user choice using if-else statements
            if (choice == 1) {
                addTwoNumbers();
            } else if (choice == 2) {
                checkEvenOdd();
            } else if (choice == 3) {
                printNumbers();
            } else if (choice == 4) {
                dayOfTheWeek();
            } else if (choice == 5) {
                exitApp();
                keepRunning = false; // Exit the loop
            } else {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.\n");
            }
        }

        // Close the scanner to prevent resource leak
        scanner.close();
    }

    /**
     * Display the application menu and get user choice
     * @return The menu option selected by user
     */
    static int displayMenu() {
        System.out.println("===STUDENT UTILITY APP===");
        System.out.println("1. Add two numbers");
        System.out.println("2. Check if a number is EVEN or ODD");
        System.out.println("3. Print numbers from 1 to N");
        System.out.println("4. Display day of the week");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        int optionSelected = scanner.nextInt();
        System.out.println(); // Empty line for better readability
        return optionSelected;
    }

    /**
     * Method to add two numbers entered by user
     * Demonstrates: arithmetic operators and user input
     */
    static void addTwoNumbers() {
        System.out.println("--- ADD TWO NUMBERS ---");
        System.out.print("Enter first number: ");
        int firstNumber = scanner.nextInt();
        System.out.print("Enter second number: ");
        int secondNumber = scanner.nextInt();
        int result = firstNumber + secondNumber;
        System.out.println("Result: " + firstNumber + " + " + secondNumber + " = " + result);
        System.out.println(); // Empty line for spacing
    }

    /**
     * Method to check if a number is EVEN or ODD
     * Demonstrates: ternary operator
     */
    static void checkEvenOdd() {
        System.out.println("--- CHECK EVEN OR ODD ---");
        System.out.print("Enter a number: ");
        int checkNumber = scanner.nextInt();
        // Using ternary operator to check even or odd
        String result = (checkNumber % 2 == 0) ? "EVEN" : "ODD";
        System.out.println("The number " + checkNumber + " is " + result);
        System.out.println(); // Empty line for spacing
    }

    /**
     * Method to print numbers from 1 to N
     * Demonstrates: for loop
     */
    static void printNumbers() {
        System.out.println("--- PRINT NUMBERS FROM 1 TO N ---");
        System.out.print("Enter a number (N): ");
        int n = scanner.nextInt();

        // Using for loop to print numbers from 1 to N
        System.out.println("Numbers from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n"); // Two new lines for spacing
    }

    /**
     * Method to display day of the week based on user input
     * Demonstrates: switch statement
     */
    static void dayOfTheWeek() {
        System.out.println("--- DAY OF THE WEEK ---");
        System.out.print("Enter a number (1-7): ");
        int day = scanner.nextInt();

        // Using switch statement to match day number to day name
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day! Please enter a number between 1 and 7.");
        }
        System.out.println(); // Empty line for spacing
    }

    /**
     * Method to exit the application
     * Displays a goodbye message
     */
    static void exitApp() {
        System.out.println("Thank you for using the Student Utility App!");
    }
}