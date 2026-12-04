package U01_fundamentals;

import java.util.Scanner;

public class N013_ternary_operator {
    public static void main(String[] args) {

        // Ternary operator (?) = Return 1 of 2 values if a condition is true
        // Syntax: variable = (condition) ? ifTrue : ifFalse;

        // ---------------------------------------------------------
        // 1. Basic Ternary Examples
        // ---------------------------------------------------------
        int score         = 75;
        String passOrFail = (score >= 60) ? "PASS" : "FAIL";
        System.out.println("Result : " + passOrFail);

        int number        = 4;
        String evenOrOdd  = (number % 2 == 0) ? "EVEN" : "ODD";
        System.out.println("Number : " + evenOrOdd);
        System.out.println();

        // ---------------------------------------------------------
        // 2. Temperature Converter (Fixed Formula + Validation)
        // ---------------------------------------------------------
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        double temp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C or F): ");
        String unit = scanner.next().toUpperCase();

        // Guard clause: catch invalid units early instead of silently miscalculating
        if (!unit.equals("C") && !unit.equals("F")) {
            System.out.println("Invalid unit! Please enter C or F.");
            scanner.close();
            return;
        }

        // Fixed F -> C: (temp - 32) * 5 / 9
        // Fixed C -> F: (temp * 9 / 5) + 32
        double newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 9 / 5) + 32;

        System.out.printf("Converted: %.1f°%s%n", newTemp, unit);

        scanner.close();
    }
}
