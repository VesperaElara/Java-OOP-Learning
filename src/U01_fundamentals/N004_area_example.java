package U01_fundamentals;

import java.util.Scanner;

public class N004_area_example {

    public static void main(String[] args) {

        // Calculate the area of a rectangle
        // Initializing variables to 0 (in Java, local variables must be initialized before use)
        double width  = 0;
        double height = 0;
        double area   = 0;

        Scanner scanner = new Scanner(System.in);

        // Prompt user for dimensions
        System.out.print("Enter the width  : ");
        width = scanner.nextDouble();

        System.out.print("Enter the height : ");
        height = scanner.nextDouble();

        // Compute the area
        area = width * height;

        // Display the result (Java supports UTF-8 characters like '²' directly in Strings)
        System.out.println("The area is      : " + area + " cm²");

        // Close the scanner to release system resources
        scanner.close();
    }
}
