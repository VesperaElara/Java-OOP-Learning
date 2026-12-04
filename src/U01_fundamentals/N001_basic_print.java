package U01_fundamentals;

// Every Java file must wrap its code inside a class matching the filename (Main.java -> Main)

public class N001_basic_print {

    // Entry point of the program (equivalent to C's int main())
    // public = accessible by the Java Virtual Machine (JVM)
    // static = JVM can run it without creating a Main object first
    // void   = returns nothing (no "return 0;" needed)
    public static void main(String[] args) {

        // Single-line comment (identical to C)

        /*
         * Multi-line comment
         * (identical to C)
         */

        // System.out.println() prints text AND automatically adds a newline (\n) at the end
        System.out.print("I like pizza!\n");
        System.out.println("It's really good!");
        System.out.println("Buy me pizza!");
    }
}
