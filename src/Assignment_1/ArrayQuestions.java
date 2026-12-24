package Assignment_1;

import java.util.Arrays;

public class ArrayQuestions {

    // Question 1: Write a program to clone an array
    public static int[] cloneArray(int[] original) {
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        return copy;
    }

    // Question 3: Write a program in Java to remove a specific element from an array
    public static int[] removeElement(int[] original, int target) {
        int indexToRemove = -1;
        for (int i = 0; i < original.length; i++) {
            if (original[i] == target) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            System.out.println("Element " + target + " not found.");
            return original;
        }

        int[] result = new int[original.length - 1];
        int j = 0;
        for (int i = 0; i < original.length; i++) {
            if (i != indexToRemove) {
                result[j] = original[i];
                j++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // Test Question 1
        System.out.println("--- Question 1: Clone Array ---");
        int[] cloned = cloneArray(numbers);
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("Cloned:   " + Arrays.toString(cloned));

        // Test Question 3
        System.out.println("\n--- Question 3: Remove Specific Element ---");
        int[] afterRemove = removeElement(numbers, 30);
        System.out.println("After removing 30: " + Arrays.toString(afterRemove));
    }
}