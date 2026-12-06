package U02_methods_and_arrays;

public class N006_2D_Arrays {

    public static void main(String[] args) {

        // 2D Array = an array of arrays (think of a main folder holding smaller folders).
        //
        // How Java differs from C:
        // - In C, a 2D array is one rigid rectangle where every row MUST have the same size.
        // - In Java, each inner array is its own independent list, so rows can have
        //   DIFFERENT lengths (e.g., 3 fruits, 3 vegetables, 4 meats).

        // =========================================================================
        // WAY 1: Putting existing 1D arrays into a 2D array
        // =========================================================================
        String[] fruits     = {"apple", "orange", "banana"};          // 3 items
        String[] vegetables = {"potato", "onion", "carrot"};          // 3 items
        String[] meats      = {"chicken", "pork", "beef", "fish"};    // 4 items

        // Each variable inside { } is one row in the 2D array
        String[][] groceriesFromVars = {fruits, vegetables, meats};

        System.out.println("--- Way 1: From Separate Arrays ---");
        printGrid(groceriesFromVars);

        // =========================================================================
        // WAY 2: Writing all inner arrays directly inside { }
        // =========================================================================
        // CRITICAL: The inner { } braces are mandatory! They tell Java where one
        // row ends and the next row begins (since rows can be different lengths).
        String[][] groceries = {
                {"apple", "orange", "banana"},          // Row 0 -> groceries[0] (length 3)
                {"potato", "onion", "carrot"},          // Row 1 -> groceries[1] (length 3)
                {"chicken", "pork", "beef", "fish"}     // Row 2 -> groceries[2] (length 4)
        };

        // Two-step indexing:
        // Step 1: [2] opens Row 2 -> {"chicken", "pork", "beef", "fish"}
        // Step 2: [1] picks item 1 inside that row ("pork") and replaces it with "eggs"
        groceries[2][1] = "eggs";

        System.out.println("\n--- Way 2: Direct 2D Array (After Replacing 'pork') ---");
        printGrid(groceries);
    }

    // Helper method: Prints every row and item cleanly
    static void printGrid(String[][] grid) {
        for (String[] row : grid) {         // Outer loop grabs one inner array (row) at a time
            for (String item : row) {       // Inner loop prints each item inside that row
                System.out.print(item + " ");
            }
            System.out.println();           // Move to the next line after finishing a row
        }
    }
}
