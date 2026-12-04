package U01_fundamentals;

public class N002_variables {

    public static void main(String[] args) {

        // ============================================================
        // VARIABLES: A reusable container for a value.
        //            A variable behaves as if it were the value it contains.
        // ============================================================

        // Primitive vs. Reference Types:
        // ------------------------------------------------------------
        // Primitive = Simple value stored directly in memory (Stack)
        // Reference = Memory address (Stack) that points to actual data on the (Heap)
        //
        // Primitive         Reference
        // ---------         ---------
        // int               String (note: capitalized in Java!)
        // double            Array
        // char              Object
        // boolean

        // ============================================================
        // 2 Steps to Creating a Variable:
        // 1. Declaration  (e.g., int age;)
        // 2. Assignment   (e.g., age = 21;)
        // ============================================================

        // Valid initialization (declaration + assignment in one step)
        int age = 21;
        System.out.println("Age: " + age);

        // ============================================================
        // JAVA vs. C GOTCHA: Strict Type Checking (Lossy Conversion)
        // ============================================================
        // In C, writing `int x = 30.5;` compiles and silently truncates to 30.
        // In Java, assigning a decimal (double) to an int throws a compile-time error:
        // "incompatible types: possible lossy conversion from double to int"
        //
        // int invalidAge = 30.5;        // ERROR: Won't compile!
        int castedAge = (int) 30.5;      // Explicit type casting works (truncates to 30)
        System.out.println("Casted age: " + castedAge);

        double price = 19.99;
        System.out.println("Price: $" + price);

        char grade = 'A';
        System.out.println("Grade: " + grade);

        boolean is_Student = true;
        System.out.println("Is a student? " + is_Student);

        String name = "John Doe";
        System.out.print("Name: " + name);

    }
}
