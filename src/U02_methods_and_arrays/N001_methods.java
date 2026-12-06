package U02_methods_and_arrays;

public class N001_methods {

    public static void main(String[] args) {

        // Overloaded methods = methods that share the same name,
        //                      but have different parameters.
        //                      Method signature = method name + parameter list.

        // Unlike C (where every function needs a unique name like add2, add3),
        // Java picks the matching method based on the arguments you pass:
        System.out.println("Sum of 2 numbers : " + add(1, 2));          // Calls 2-parameter version (3.0)
        System.out.println("Sum of 3 numbers : " + add(1, 2, 3));       // Calls 3-parameter version (6.0)
        System.out.println("Sum of 4 numbers : " + add(1, 2, 3, 4));    // Calls 4-parameter version (10.0)
    }

    // Overloaded method #1: accepts 2 double parameters
    // Note: 'static' lets main() call these methods directly without creating an object first
    static double add(double a, double b) {
        return a + b;
    }

    // Overloaded method #2: accepts 3 double parameters
    static double add(double a, double b, double c) {
        return a + b + c;
    }

    // Overloaded method #3: accepts 4 double parameters
    static double add(double a, double b, double c, double d) {
        return a + b + c + d;
    }
}
