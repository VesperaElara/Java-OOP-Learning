package U01_fundamentals;

import java.util.Random;
import java.util.Scanner;

public class N018_number_guessing_game {
    public static void main(String[] args) {

        Random random   = new Random();
        Scanner scanner = new Scanner(System.in);

        int min          = 1;
        int max          = 100;
        int randomNumber = random.nextInt(min, max + 1); // Inclusive of 1, exclusive of 101
        int guess;
        int attempts     = 0;

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number between %d-%d%n", min, max);

        do {
            System.out.print("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("TOO LOW! Try again");
            }
            else if (guess > randomNumber) {
                System.out.println("TOO HIGH! Try again");
            }
            else {
                System.out.println("CORRECT! The number was " + randomNumber);
                System.out.println("# of attempts: " + attempts);
            }
        } while (guess != randomNumber);

        scanner.close();
    }
}
