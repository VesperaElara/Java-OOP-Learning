package U02_methods_and_arrays;

import java.util.Random;
import java.util.Scanner;

public class N009_Slot_Machine {

    // Shared class-level Scanner across main(), getValidBet(), and askPlayAgain()
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    // Note: If your terminal prints '?' instead of emojis, swap these for:
    // {"[7]", "[BAR]", "[CHERRY]", "[BELL]", "[STAR]"}
    static final String[] SYMBOLS = {"🍒", "🍉", "🍋", "🔔", "⭐"};

    public static void main(String[] args) {

        int balance = 100;
        int bet;
        int payout;

        printWelcomeBanner(balance);

        while (balance > 0) {
            System.out.println("\nCurrent Balance : $" + balance);

            // 1. Get a validated bet amount
            bet = getValidBet(balance);
            balance -= bet;

            // 2. Spin the 3 reels and display the row
            System.out.println("Spinning...");
            String[] row = spinRow();
            printRow(row);

            // 3. Calculate payout based on matching symbols
            payout = calculatePayout(row, bet);

            if (payout > 0) {
                System.out.println("JACKPOT! You won $" + payout + "!");
                balance += payout;
            } else {
                System.out.println("Sorry, you lost this round.");
            }

            // 4. Check if the player is out of money or wants to cash out
            if (balance == 0) {
                System.out.println("\nYou're out of funds! Game over.");
                break;
            }

            if (!askPlayAgain()) {
                break;
            }
        }

        System.out.println("\n====================================");
        System.out.println("GAME OVER! Final Balance : $" + balance);
        System.out.println("====================================");

        scanner.close();
    }

    // Method #1: Displays rules and payout multipliers
    static void printWelcomeBanner(int startingBalance) {
        System.out.println("====================================");
        System.out.println("      WELCOME TO JAVA SLOTS");
        System.out.println("====================================");
        System.out.println("Symbols          : 🍒 🍉 🍋 🔔 ⭐");
        System.out.println("Starting Balance : $" + startingBalance);
        System.out.println("------------------------------------");
        System.out.println("Payouts (3 of a kind):");
        System.out.println("  🍒 = 3x | 🍉 = 4x | 🍋 = 5x | 🔔 = 10x | ⭐ = 20x");
        System.out.println("Payouts (2 adjacent matching):");
        System.out.println("  🍒 = 2x | 🍉 = 2x | 🍋 = 3x | 🔔 = 4x  | ⭐ = 5x");
        System.out.println("====================================");
    }

    // Method #2: Ensures bet is > 0 and <= current balance
    static int getValidBet(int balance) {
        int bet;

        while (true) {
            System.out.print("Place your bet amount : $");
            bet = scanner.nextInt();
            scanner.nextLine(); // Flush leftover newline

            if (bet > balance) {
                System.out.println("INSUFFICIENT FUNDS. Max bet is $" + balance + ".");
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than $0.");
            } else {
                return bet;
            }
        }
    }

    // Method #3: Generates and returns a 3-element String array representing one spin
    static String[] spinRow() {
        String[] row = new String[3];

        for (int i = 0; i < row.length; i++) {
            row[i] = SYMBOLS[random.nextInt(SYMBOLS.length)];
        }

        return row;
    }

    // Method #4: Formats the 3 symbols neatly using String.join()
    static void printRow(String[] row) {
        System.out.println("**************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("**************");
    }

    // Method #5: Checks for 3-of-a-kind or 2-adjacent matches and returns winnings
    static int calculatePayout(String[] row, int bet) {
        // Case 1: All 3 symbols match (index 0 == 1 == 2)
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20;
                default   -> 0;
            };
        }

        // Case 2: First two symbols match (index 0 == 1)
        if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍒", "🍉" -> bet * 2;
                case "🍋"       -> bet * 3;
                case "🔔"       -> bet * 4;
                case "⭐"       -> bet * 5;
                default         -> 0;
            };
        }

        // Case 3: Last two symbols match (index 1 == 2)
        if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍒", "🍉" -> bet * 2;
                case "🍋"       -> bet * 3;
                case "🔔"       -> bet * 4;
                case "⭐"       -> bet * 5;
                default         -> 0;
            };
        }

        return 0;
    }

    // Method #6: Prompts user to continue or cash out
    static boolean askPlayAgain() {
        while (true) {
            System.out.print("Do you want to play again? (Y/N) : ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("Y")) return true;
            if (choice.equals("N")) return false;

            System.out.println("Please enter Y or N.");
        }
    }
}
