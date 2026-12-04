package U01_fundamentals;

import java.util.Scanner;

public class N012_substrings {
    public static void main(String[] args) {

        // .substring() = A method used to extract a portion of a string
        // Syntax: .substring(start, end) -> 'start' is inclusive, 'end' is exclusive

        // ---------------------------------------------------------
        // 1. Hardcoded indices (only works for fixed-length strings)
        // ---------------------------------------------------------
        String sampleEmail = "abc123@gmail.com";
        String fixedUser   = sampleEmail.substring(0, 6); // Indices 0 to 5 ("abc123")
        String fixedDomain = sampleEmail.substring(7);    // Index 7 to end ("gmail.com")

        System.out.println("--- Fixed Substring Demo ---");
        System.out.println("Sample Email : " + sampleEmail);
        System.out.println("Username     : " + fixedUser);
        System.out.println("Domain       : " + fixedDomain);
        System.out.println();

        // ---------------------------------------------------------
        // 2. Dynamic indices with .indexOf() (works for any length)
        // ---------------------------------------------------------
        String dynamicEmail  = "student_name123@gmail.com";
        String dynamicUser   = dynamicEmail.substring(0, dynamicEmail.indexOf("@"));
        String dynamicDomain = dynamicEmail.substring(dynamicEmail.indexOf("@") + 1); // +1 skips the '@'

        System.out.println("--- Dynamic Substring Demo ---");
        System.out.println("Dynamic Email: " + dynamicEmail);
        System.out.println("Username     : " + dynamicUser);
        System.out.println("Domain       : " + dynamicDomain);
        System.out.println();

        // ---------------------------------------------------------
        // 3. Interactive Email Slicer with Validation
        // ---------------------------------------------------------
        Scanner scanner = new Scanner(System.in);

        String email;
        String username;
        String domain;

        System.out.print("Enter your email: ");
        email = scanner.nextLine();

        // Check for '@' before slicing to prevent a StringIndexOutOfBoundsException (-1 index)
        if (email.contains("@")) {
            username = email.substring(0, email.indexOf("@"));
            domain   = email.substring(email.indexOf("@") + 1);

            System.out.println("Username : " + username);
            System.out.println("Domain   : " + domain);
        }
        else {
            System.out.println("Emails must contain @");
        }

        scanner.close();
    }
}
