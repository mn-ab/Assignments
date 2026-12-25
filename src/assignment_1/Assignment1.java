
package assignment_1;

import java.util.Random;

public class Assignment1 {

    // Question 1: Clone an array
    public static int[] cloneArray(int[] numbers) {
        return numbers.clone();
    }

    // Question 2: Remove a random element from an array
    public static int[] removeRandomElement(int[] numbers) {
        if (numbers.length == 0) {
            return numbers;
        }

        Random random = new Random();
        int index = random.nextInt(numbers.length);

        return removeAtIndex(numbers, index);
    }

    // Question 3: Remove a specific element from an array
    public static int[] removeSpecificElement(int[] numbers, int element) {
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == element) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return numbers;
        }

        return removeAtIndex(numbers, index);
    }

    // Helper method for Questions 2 and 3
    private static int[] removeAtIndex(int[] numbers, int index) {
        int[] result = new int[numbers.length - 1];

        for (int i = 0, j = 0; i < numbers.length; i++) {
            if (i != index) {
                result[j] = numbers[i];
                j++;
            }
        }

        return result;
    }

    // Question 4: Reverse an array
    public static void reverseArray(int[] numbers) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }
    }

    // Helper method to print an array
    public static void printArray(int[] numbers) {
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // Test Question 1
        System.out.print("Q1 - Cloned Array: ");
        printArray(cloneArray(numbers));

        // Test Question 2
        System.out.print("Q2 - Remove Random Element: ");
        printArray(removeRandomElement(numbers));

        // Test Question 3
        System.out.print("Q3 - Remove Element 30: ");
        printArray(removeSpecificElement(numbers, 30));

        // Test Question 4
        int[] reversed = numbers.clone();
        reverseArray(reversed);

        System.out.print("Q4 - Reversed Array: ");
        printArray(reversed);
    }
}
