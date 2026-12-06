package U02_methods_and_arrays;

public class N007_Varargs {

    public static void main(String[] args) {

        // Varargs (Variable Arguments) = allows a method to accept a varying number
        //                                of arguments (0, 1, 2, or more) without
        //                                writing multiple overloaded methods.
        //
        // How it works under the hood:
        // Java automatically packs all passed arguments into an ARRAY (e.g., int[] numbers).
        // The '...' (ellipsis) is the syntax that tells Java to create that array.

        System.out.println("Sum of 0 numbers : " + add());                  // 0
        System.out.println("Sum of 2 numbers : " + add(1, 2));              // 3
        System.out.println("Sum of 4 numbers : " + add(1, 2, 3, 4));        // 10
        System.out.println("Sum of 6 numbers : " + add(10, 20, 30, 40, 50, 60)); // 210

        // You can also pass an existing array directly into a varargs method!
        int[] presetValues = {5, 10, 15};
        System.out.println("Sum of array     : " + add(presetValues));      // 30

        // Bonus example: Mixing a normal parameter with varargs
        System.out.println("\nAverage score    : " + average("Math", 85.0, 90.5, 94.5));
    }

    // Method #1: Basic varargs method (from screenshot)
    // Inside this method, 'numbers' behaves just like a standard int[] array.
    static int add(int... numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    // Method #2: Combining a regular parameter with a varargs parameter
    // RULE 1: A method can have AT MOST ONE varargs parameter.
    // RULE 2: The varargs parameter MUST always be the LAST parameter in the list.
    static double average(String subject, double... scores) {
        if (scores.length == 0) {
            return 0;   // Guard clause prevents division by zero if no scores are passed
        }

        double sum = 0;
        for (double score : scores) {
            sum += score;
        }

        System.out.print("Subject: " + subject + " (" + scores.length + " tests)");
        return sum / scores.length;
    }
}
