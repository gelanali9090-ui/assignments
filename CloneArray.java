package assignment_1;

import java.util.Arrays;

public class CloneArray {
    public static void main(String[] args) {

        // Question 1: Clone an array
        int[] originalArray = {10, 20, 30, 40, 50};

        // Create a copy of the original array.
        int[] clonedArray = originalArray.clone();

        // Display the original array and its clone.
        System.out.println("Original array: " + Arrays.toString(originalArray));
        System.out.println("Cloned array:   " + Arrays.toString(clonedArray));
    }
}
