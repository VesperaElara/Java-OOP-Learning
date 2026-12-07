package U02_methods_and_arrays;

import java.util.Random;
import java.util.Scanner;

public class N008_Rock_Paper_Scissors {

    // Shared across main() and getPlayerMove()
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Random random = new Random();
        String[] choices = {"rock", "paper", "scissors"};

        int playerWins = 0;
        int computerWins = 0;
        int ties = 0;

        System.out.println("====================================");
        System.out.println("   ROCK - PAPER - SCISSORS GAME");
        System.out.println("====================================");

        while (true) {
            String playerMove = getPlayerMove();

            // Exit condition: break out of the game loop when the user types "exit"
            if (playerMove.equals("exit")) {
                break;
            }

            // Pick a random index (0, 1, or 2) from the choices array
            String computerMove = choices[random.nextInt(choices.length)];
            System.out.println("Computer chose : " + computerMove);

            // Determine round outcome and update counters
            if (playerMove.equals(computerMove)) {
                System.out.println("Result         : It's a tie!");
                ties++;
            } else if ((playerMove.equals("rock") && computerMove.equals("scissors")) ||
                    (playerMove.equals("paper") && computerMove.equals("rock")) ||
                    (playerMove.equals("scissors") && computerMove.equals("paper"))) {
                System.out.println("Result         : You win this round!");
                playerWins++;
            } else {
                System.out.println("Result         : Computer wins this round!");
                computerWins++;
            }
        }

        // Display the final scoreboard and overall winner once the user exits
        printFinalResults(playerWins, computerWins, ties);

        scanner.close();
    }

    // Helper method: Keeps prompting until the user enters a valid move or "exit"
    static String getPlayerMove() {
        String move;

        while (true) {
            System.out.print("\nEnter move (rock, paper, scissors) or 'exit' : ");
            move = scanner.nextLine().trim().toLowerCase();

            if (move.equals("rock") || move.equals("paper") ||
                    move.equals("scissors") || move.equals("exit")) {
                return move;
            }

            System.out.println("Invalid input! Please type rock, paper, scissors, or exit.");
        }
    }

    // Helper method: Prints the final tally and declares the overall champion
    static void printFinalResults(int playerWins, int computerWins, int ties) {
        System.out.println("\n====================================");
        System.out.println("            FINAL SCOREBOARD");
        System.out.println("====================================");
        System.out.println("Your Wins     : " + playerWins);
        System.out.println("Computer Wins : " + computerWins);
        System.out.println("Ties          : " + ties);
        System.out.println("------------------------------------");

        if (playerWins > computerWins) {
            System.out.println("OVERALL WINNER: YOU WIN!");
        } else if (computerWins > playerWins) {
            System.out.println("OVERALL WINNER: COMPUTER WINS!");
        } else {
            System.out.println("OVERALL WINNER: IT'S AN OVERALL TIE!");
        }
        System.out.println("====================================");
    }
}