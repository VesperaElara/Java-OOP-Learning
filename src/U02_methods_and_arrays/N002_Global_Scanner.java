package U02_methods_and_arrays;

import java.util.Scanner;

public class N002_Global_Scanner {

    // Class-level variable (Java's equivalent to a 'global' variable in C).
    // Shared across main(), getValidChoice(), deposit(), and withdraw().
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0.0;

        while (true) {
            printMenu();

            // Guaranteed to return a valid integer between 1 and 4
            int choice = getValidChoice();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> {
                    System.out.println("\n***************************");
                    System.out.println("Thank you! Have a nice day!");
                    System.out.println("***************************");
                    scanner.close();
                    return; // Early return exits main() and ends the program
                }
            }
        }
    }

    // Method #1: Prints the menu options
    static void printMenu() {
        System.out.println("\n***************");
        System.out.println("BANKING PROGRAM");
        System.out.println("***************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("***************");
    }

    // Method #2: Uses a do-while loop + global Scanner to guarantee valid input (1-4)
    static int getValidChoice() {
        int choice;

        do {
            System.out.print("Enter your choice (1-4) : ");
            choice = scanner.nextInt();

            if (choice < 1 || choice > 4) {
                System.out.println("INVALID CHOICE. Must be between 1 and 4.");
            }
        } while (choice < 1 || choice > 4);

        return choice;
    }

    // Method #3: Displays the current balance
    static void showBalance(double balance) {
        System.out.println("***************");
        System.out.printf("Current Balance : $%.2f\n", balance);
    }

    // Method #4: Uses global Scanner + guard clause for deposits
    static double deposit() {
        System.out.print("Enter amount to deposit : ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return 0;
        }

        System.out.printf("Deposited : $%.2f\n", amount);
        return amount;
    }

    // Method #5: Uses global Scanner + guard clauses for withdrawals
    static double withdraw(double balance) {
        System.out.print("Enter amount to withdraw : ");
        double amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("INSUFFICIENT FUNDS.");
            return 0;
        }

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return 0;
        }

        System.out.printf("Withdrew : $%.2f\n", amount);
        return amount;
    }
}
