package U01_fundamentals;

import java.util.Scanner;

public class N017_while_do_while {
    public static void main(String[] args) {

        // while loop    = Repeats code while a boolean condition remains true (0 or more times)
        // do-while loop = Executes code once first, then repeats while condition is true (1 or more times)

        Scanner scanner = new Scanner(System.in);

        // ---------------------------------------------------------
        // 1. Standard while loop (checks condition BEFORE running)
        // ---------------------------------------------------------
        String response = "";

        while (!response.equals("Q")) {
            System.out.println("You are playing a game");
            System.out.print("Press Q to quit: ");
            response = scanner.next().toUpperCase();
        }
        System.out.println("You have quit the game");
        System.out.println();

        // ---------------------------------------------------------
        // 2. do-while loop (runs ONCE before checking condition)
        // ---------------------------------------------------------
        int number;

        do {
            System.out.print("Enter a number between 1 - 10: ");
            number = scanner.nextInt();
        } while (number < 1 || number > 10); // Semicolon required at the end, just like C!

        System.out.println("You picked " + number);

        scanner.close();
    }
}
