package U01_fundamentals;

import java.util.Scanner;

public class N016_logical_operators {
    public static void main(String[] args) {

        // Logical Operators:
        // && (AND) -> Both conditions must be true
        // || (OR)  -> At least one condition must be true
        // !  (NOT) -> Reverses the boolean state of a condition

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your new username: ");
        String username = scanner.nextLine();

        // 1. Check length using OR (||) — invalid if too short OR too long
        if (username.length() < 4 || username.length() > 12) {
            System.out.println("Username must be between 4-12 characters");
            scanner.close();
            return;
        }

        // 2. Check forbidden characters using NOT (!) and OR (||)
        // Reads as: "If username does NOT contain a space AND does NOT contain an underscore..."
        if (!username.contains(" ") && !username.contains("_")) {
            System.out.println("Welcome " + username);
        }
        else {
            System.out.println("Username must not contain spaces or underscores");
        }

        scanner.close();
    }
}
