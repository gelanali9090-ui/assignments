package assignment_1;

import java.util.Arrays;

public class RemoveSpecificElement {

    // Question 3: Remove a specific element from an array.
    // This method removes the first occurrence of the given value.
    public static int[] removeSpecificElement(int[] array, int valueToRemove) {

        int position = -1;

        // Find the first occurrence of the value.
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valueToRemove) {
                position = i;
                break;
            }
        }

        // If the value does not exist, return the original array.
        if (position == -1) {
            return array;
        }

        // Create a new array that is one element shorter.
        int[] result = new int[array.length - 1];

        // Copy all elements except the element at the found position.
        for (int i = 0, j = 0; i < array.length; i++) {
            if (i != position) {
                result[j] = array[i];
                j++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        int valueToRemove = 30;

        int[] updatedArray = removeSpecificElement(numbers, valueToRemove);

        System.out.println("Original array: " + Arrays.toString(numbers));
        System.out.println("Element to remove: " + valueToRemove);
        System.out.println("Array after removal: " + Arrays.toString(updatedArray));
    }
}
