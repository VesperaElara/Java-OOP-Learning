package U01_fundamentals;

public class N010_string_methods {

    public static void main(String[] args) {

        String name = "Bro Code";

        // ==========================================
        // 1. INSPECTING STRINGS (LENGTH & INDEXING)
        // ==========================================
        int length    = name.length();         // Returns total characters (like strlen() in C) -> 8
        char letter   = name.charAt(0);        // Returns char at index 0 (like name[0] in C) -> 'B'
        int index     = name.indexOf(" ");     // First index of " " (-1 if not found) -> 3
        int lastIndex = name.lastIndexOf("o"); // Last index of "o" -> 5

        System.out.println("Original   : " + name);
        System.out.println("Length     : " + length);
        System.out.println("First char : " + letter);
        System.out.println("Space at   : " + index);
        System.out.println("Last 'o'   : " + lastIndex);

        System.out.println();

        // ==========================================
        // 2. MODIFYING STRINGS (IMMUTABILITY)
        // ==========================================
        // Strings in Java are immutable—these methods return a NEW String,
        // so you must reassign `name = ...` to save the change.

        // name = name.toUpperCase();      // "BRO CODE"
        // name = name.toLowerCase();      // "bro code"
        // name = name.trim();             // Removes leading and trailing whitespace
        // name = name.replace("o", "a");  // "Bra Cade"

        // ==========================================
        // 3. BOOLEAN CHECKS
        // ==========================================
        System.out.println("Is empty?  : " + name.isEmpty()); // true if length == 0, else false
    }
}
