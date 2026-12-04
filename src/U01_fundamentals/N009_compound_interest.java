package U01_fundamentals;

import java.util.Scanner;

public class N009_compound_interest {

    public static void main(String[] args) {

        // Compound Interest Calculator
        // Formula: A = P * (1 + r / n)^(n * t)

        Scanner scanner = new Scanner(System.in);

        double principal;       // P: initial amount invested/borrowed
        double rate;            // r: annual interest rate (in decimal form)
        int timesCompounded;    // n: number of times interest is compounded per year
        int years;              // t: number of years
        double amount;          // A: final accumulated amount

        System.out.print("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = scanner.nextDouble() / 100; // Convert percentage (e.g., 5%) to decimal (0.05)

        System.out.print("Enter the # of times compounded per year: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the # of years: ");
        years = scanner.nextInt();

        // Calculate compound interest using Math.pow(base, exponent)
        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.println("The amount after " + years + " years is: $" + amount);

        // Optional: Using printf from N008 to round currency to 2 decimal places
        // System.out.printf("The amount after %d years is: $%,.2f\n", years, amount);

        scanner.close();
    }
}
