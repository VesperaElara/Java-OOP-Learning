package U01_fundamentals;

import java.util.Scanner;

public class N003_Scanner {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Reading Strings (text)
        System.out.print("Enter your name                 : ");
        String name = scanner.nextLine();

        // 2. Reading Integers (whole numbers)
        // Note: Typing a decimal like 25.9 here will crash with an InputMismatchException
        System.out.print("Enter your age                  : ");
        int age = scanner.nextInt();

        // 3. Reading Doubles (decimal numbers)
        System.out.print("What is your GPA                : ");
        double gpa = scanner.nextDouble();

        // 4. Reading Booleans (true or false)
        System.out.print("Are you a student? (true/false) : ");
        boolean isStudent = scanner.nextBoolean();

        // IMPORTANT BUFFER FIX:
        // nextInt(), nextDouble(), and nextBoolean() only read the value and leave
        // the trailing '\n' (Enter key) in the input buffer. We call nextLine() once
        // to consume that leftover newline (just like calling getchar() in C before fgets).
        scanner.nextLine();

        // 5. Reading another String after numeric/boolean input
        System.out.print("Enter your favorite color       : ");
        String color = scanner.nextLine();

        // Output summary
        System.out.println("\n--- User Summary ---");
        System.out.println("Name           : " + name);
        System.out.println("Age            : " + age + " years old");
        System.out.println("GPA            : " + gpa);
        System.out.println("Student status : " + isStudent);
        System.out.println("Favorite color : " + color);

        scanner.close();
    }
}
