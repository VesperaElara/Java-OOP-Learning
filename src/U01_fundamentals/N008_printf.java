package U01_fundamentals;

import java.util.Scanner;

public class N008_printf {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ==========================================
        // 1. PRECISION PRACTICE (CIRCLE & SPHERE)
        // ==========================================
        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;
        area          = Math.PI * Math.pow(radius, 2);
        volume        = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        // %.1f rounds the floating-point output to 1 decimal place
        System.out.printf("The circumference is : %.1fcm\n", circumference);
        System.out.printf("The area is          : %.1fcm²\n", area);
        System.out.printf("The volume is        : %.1fcm³\n", volume);

        System.out.println(); // Blank line for clean console spacing

        // ==========================================
        // 2. PRINTF SYNTAX & SPECIFIER CHARACTERS
        // ==========================================
        // Format: %[flags][width][.precision][specifier-character]

        String name       = "Spongebob";
        char firstLetter  = 'S';
        int age           = 30;
        double height     = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name);                           // %s = String
        System.out.printf("Your name starts with a %c\n", firstLetter);  // %c = char
        System.out.printf("You are %d years old\n", age);                // %d = int (decimal integer)
        System.out.printf("You are %f inches tall\n", height);           // %f = double / float
        System.out.printf("Employed: %b\n", isEmployed);                 // %b = boolean (Java-specific!)

        // Multiple placeholders in one statement
        System.out.printf("%s is %d years old\n", name, age);

        System.out.println();

        // ==========================================
        // 3. FLAGS (+, comma, parentheses, space)
        // ==========================================
        // +     = output a plus (+) sign for positive numbers
        // ,     = comma grouping separator for thousands
        // (     = negative numbers are enclosed in ()
        // space = display a minus if negative, leading space if positive

        // --- Flag: '+' (Show sign) ---
        double price1 = 9.99;
        double price2 = 100.15;
        double price3 = -54.01;

        System.out.printf("%+.2f\n", price1);  // +9.99
        System.out.printf("%+.2f\n", price2);  // +100.15
        System.out.printf("%+.2f\n", price3);  // -54.01

        System.out.println();

        // --- Flag: ',' (Thousands separator) ---
        price1 = 9000.99;
        price2 = 100000.15;
        price3 = -54000.01;

        System.out.printf("%,.2f\n", price1);  // 9,000.99
        System.out.printf("%,.2f\n", price2);  // 100,000.15
        System.out.printf("%,.2f\n", price3);  // -54,000.01

        System.out.println();

        // --- Flag: '(' (Accounting-style negatives) ---
        price1 = 9.99;
        price2 = 100.15;
        price3 = -54.01;

        System.out.printf("%(.2f\n", price1);  // 9.99
        System.out.printf("%(.2f\n", price2);  // 100.15
        System.out.printf("%(.2f\n", price3);  // (54.01)

        System.out.println();

        // ==========================================
        // 4. WIDTH & PADDING
        // ==========================================
        // 0               = zero padding
        // positive number = right-justified padding (spaces on the left)
        // negative number = left-justified padding (spaces on the right)

        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        // --- Zero padding (%04d) ---
        System.out.printf("%04d\n", id1);  // 0001
        System.out.printf("%04d\n", id2);  // 0023
        System.out.printf("%04d\n", id3);  // 0456
        System.out.printf("%04d\n", id4);  // 7890

        System.out.println();

        // --- Right-justified padding (%4d) ---
        System.out.printf("%4d\n", id1);   // "   1"
        System.out.printf("%4d\n", id2);   // "  23"
        System.out.printf("%4d\n", id3);   // " 456"
        System.out.printf("%4d\n", id4);   // "7890"

        System.out.println();

        // --- Left-justified padding (%-4d) ---
        System.out.printf("%-4d\n", id1);  // "1   "
        System.out.printf("%-4d\n", id2);  // "23  "
        System.out.printf("%-4d\n", id3);  // "456 "
        System.out.printf("%-4d\n", id4);  // "7890"

        scanner.close();
    }
}
