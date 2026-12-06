package U02_methods_and_arrays;

import java.util.Scanner;

public class N004_Array_User_Input {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // =========================================================================
        // PART 1: Allocating an array with a fixed size (from Screenshot 1)
        // =========================================================================
        // Unlike C (where 'char* foods[3];' lives on the stack with garbage values),
        // 'new String[3]' allocates memory on the heap and initializes slots to null.
        String[] presetFoods = new String[3];

        presetFoods[0] = "pizza";
        presetFoods[1] = "taco";
        presetFoods[2] = "hamburger";

        System.out.println("--- Preset Menu ---");
        for (String food : presetFoods) {
            System.out.println(food);
        }

        // =========================================================================
        // PART 2: Sizing an array dynamically at runtime (from Screenshot 2)
        // =========================================================================
        String[] foods;     // Declare the array reference first (currently null)
        int size;

        System.out.print("\nWhat # of food do you want : ");
        size = scanner.nextInt();
        scanner.nextLine(); // Clear the leftover '\n' from the input buffer

        // Allocate the exact size requested by the user (no malloc() needed!)
        foods = new String[size];

        // Standard for-loop is required here because we need the index 'i' to assign values
        for (int i = 0; i < foods.length; i++) {
            System.out.print("Enter food #" + (i + 1) + "              : ");
            foods[i] = scanner.nextLine();
        }

        // Enhanced for-loop works great once we only need to read the elements
        System.out.println("\n--- Your Custom Order ---");
        for (String food : foods) {
            System.out.println(food);
        }

        scanner.close();
    }
}
