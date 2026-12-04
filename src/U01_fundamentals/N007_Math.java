package U01_fundamentals;

import java.util.Scanner;

// Note: No import needed for Math—it lives in java.lang, which is imported automatically
public class N007_Math {

    public static void main(String[] args) {

        // 1. Built-in Math Constants (replace C's M_PI / M_E macros)
        System.out.println("--- Math Constants ---");
        System.out.println("PI               : " + Math.PI);
        System.out.println("Euler's number E : " + Math.E);

        // 2. Common Math Methods (similar to <math.h> in C, no -lm linker flag required)
        System.out.println("\n--- Math Methods ---");
        System.out.println("pow(2, 5)        : " + Math.pow(2, 5));     // 2^5 = 32.0
        System.out.println("abs(-5)          : " + Math.abs(-5));       // Absolute value = 5
        System.out.println("sqrt(9)          : " + Math.sqrt(9));       // Square root = 3.0
        System.out.println("round(3.14)      : " + Math.round(3.14));   // Nearest integer = 3
        System.out.println("ceil(3.14)       : " + Math.ceil(3.14));    // Always rounds up = 4.0
        System.out.println("floor(3.99)      : " + Math.floor(3.99));   // Always rounds down = 3.0
        System.out.println("max(10, 20)      : " + Math.max(10, 20));   // Larger value = 20
        System.out.println("min(10, 20)      : " + Math.min(10, 20));   // Smaller value = 10

        // 3. Circle & Sphere Geometry Exercise
        Scanner scanner = new Scanner(System.in);

        double radius;
        double circumference;
        double area;
        double volume;

        System.out.println("\n--- Circle & Sphere Calculator ---");
        System.out.print("Enter the radius : ");
        radius = scanner.nextDouble();

        // Formulas using Math.PI and Math.pow()
        circumference = 2 * Math.PI * radius;
        area          = Math.PI * Math.pow(radius, 2);
        volume        = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.println("Circumference    : " + circumference + " cm");
        System.out.println("Area             : " + area + " cm²");
        System.out.println("Volume           : " + volume + " cm³");

        scanner.close();
    }
}
