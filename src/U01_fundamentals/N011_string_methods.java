package U01_fundamentals;

public class N011_string_methods {
    public static void main(String[] args) {

        String name = "Bro Code";

        // 1. Check if a string has 0 characters (length == 0)
        if (name.isEmpty()) {
            System.out.println("Your name is empty");
        }
        else {
            System.out.println("Hello " + name);
        }

        // 2. Check if a string contains a specific sequence of characters
        if (name.contains(" ")) {
            System.out.println("Your name contains a space");
        }
        else {
            System.out.println("Your name DOESN'T contain any spaces");
        }

        // 3. Compare two strings for equality, ignoring uppercase/lowercase differences
        // Note: In Java, always use .equals() or .equalsIgnoreCase() instead of == for Strings!
        if (name.equalsIgnoreCase("password")) {
            System.out.println("Your name can't be password");
        }
        else {
            System.out.println("Hello " + name);
        }
    }
}
