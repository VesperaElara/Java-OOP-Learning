package U02_methods_and_arrays;

import java.util.Arrays;

public class N003_Arrays {

    public static void main(String[] args) {

        // Array = a fixed-size collection of values of the SAME data type.
        // Note: In Java, the square brackets [] typically go after the data type
        // (e.g., String[] fruits) rather than after the variable name like in C.
        String[] fruits = {"apple", "orange", "banana", "coconut"};

        // 1. Accessing & modifying elements (0-indexed, just like C)
        // fruits[0] = "pineapple";

        // 2. Built-in length property
        // Unlike C (where you need 'sizeof(arr) / sizeof(arr[0])'), Java arrays
        // track their own size via the '.length' property (no parentheses!).
        int numOfFruits = fruits.length;
        System.out.println("Total fruits : " + numOfFruits);

        // 3. Useful java.util.Arrays utility methods
        Arrays.sort(fruits);                    // Sorts the array in-place (alphabetically/ascending)
        // Arrays.fill(fruits, "pineapple");    // Overwrites every element with "pineapple"

        // 4. Enhanced for-loop (for-each loop)
        // Reads as: "for each String 'fruit' inside the 'fruits' array"
        System.out.println("\n--- Sorted Fruits ---");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
