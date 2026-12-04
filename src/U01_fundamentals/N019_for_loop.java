package U01_fundamentals;

import java.util.Scanner;

public class N019_for_loop {
    public static void main(String[] args) throws InterruptedException {

        // for loop = Executes a block of code a fixed number of times (identical to C)

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many seconds to countdown from?: ");
        int start = scanner.nextInt();

        for (int i = start; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000); // Pauses execution for 1000 milliseconds (1 second)
        }

        System.out.println("HAPPY NEW YEAR!");

        scanner.close();
    }
}
