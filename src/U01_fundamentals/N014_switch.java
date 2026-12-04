package U01_fundamentals;

import java.util.Scanner;

public class N014_switch {
    public static void main(String[] args) {

        // Enhanced switch = A modern replacement for many else-if statements (Java 14+ feature)
        // Uses arrow syntax (->), supports multiple comma-separated labels, and eliminates 'break;'

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the day of the week: ");
        String day = scanner.nextLine().trim();

        // Normalize input to Title Case (e.g., "monday" -> "Monday") so case sensitivity doesn't break matches
        if (!day.isEmpty()) {
            day = day.substring(0, 1).toUpperCase() + day.substring(1).toLowerCase();
        }

        switch (day) {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" ->
                    System.out.println("It is a weekday 😩");
            case "Saturday", "Sunday" ->
                    System.out.println("It is the weekend 😀");
            default ->
                    System.out.println(day + " is not a day");
        }

        scanner.close();
    }
}
