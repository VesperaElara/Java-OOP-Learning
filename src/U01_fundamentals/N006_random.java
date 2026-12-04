package U01_fundamentals;

// Import the Random class (replaces C's <stdlib.h> rand() and <time.h> srand())
import java.util.Random;

public class N006_random {

    public static void main(String[] args) {

        // Create a Random object (automatically seeds itself—no srand(time(NULL)) needed)
        Random random = new Random();

        // 1. Random Integers: nextInt(origin, bound)
        // Lower bound (1) is inclusive, upper bound (101) is exclusive -> generates 1 to 100
        int number1 = random.nextInt(1, 101);
        int number2 = random.nextInt(1, 101);
        int number3 = random.nextInt(1, 101);

        System.out.println("--- Random Integers (1-100) ---");
        System.out.println("Number 1 : " + number1);
        System.out.println("Number 2 : " + number2);
        System.out.println("Number 3 : " + number3);

        // 2. Random Double: nextDouble()
        // Generates a random decimal between 0.0 (inclusive) and 1.0 (exclusive)
        double decimalNumber = random.nextDouble();

        System.out.println("\n--- Random Double (0.0-1.0) ---");
        System.out.println("Decimal  : " + decimalNumber);

        // 3. Random Boolean: nextBoolean()
        // Generates either true or false with equal probability (50/50 coin flip)
        boolean isHeads = random.nextBoolean();

        System.out.println("\n--- Random Boolean (Coin Flip) ---");
        if (isHeads) {
            System.out.println("Result   : HEADS");
        } else {
            System.out.println("Result   : TAILS");
        }
    }
}
