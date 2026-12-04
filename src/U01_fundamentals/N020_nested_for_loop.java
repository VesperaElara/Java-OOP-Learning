package U01_fundamentals;

import java.util.Scanner;

public class N020_nested_for_loop {

    public static void main(String[] args) {

        // Nested Loop = A loop inside another loop.
        //               Often used for matrices, grids, or 2D data structures.

        Scanner scanner = new Scanner(System.in);

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the # of rows   : ");
        rows = scanner.nextInt();

        System.out.print("Enter the # of columns: ");
        columns = scanner.nextInt();

        System.out.print("Enter the symbol to use: ");
        symbol = scanner.next().charAt(0); // Reads the next token as a String and extracts its first character

        // Outer loop handles the rows (vertical movement)
        for (int i = 0; i < rows; i++) {

            // Inner loop handles the columns (horizontal movement across each row)
            for (int j = 0; j < columns; j++) {
                System.out.print(symbol);
            }

            // Moves the cursor to the next line after completing a full row
            System.out.println();
        }

        scanner.close();
    }
}
