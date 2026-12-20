package assignment_1;

import java.util.Stack;

public class Question2_SortStackUsingAnotherStack {
    // Assignment 2 - Question 2: Sort a stack using only one additional stack.
    // After sorting, the smallest value is at the top of the original stack.
    public static Stack<Integer> sortStack(Stack<Integer> input) {
        Stack<Integer> temporary = new Stack<>();

        while (!input.isEmpty()) {
            int current = input.pop();

            // Move larger values back until the correct position is found.
            while (!temporary.isEmpty() && temporary.peek() > current) {
                input.push(temporary.pop());
            }
            temporary.push(current);
        }

        // Restore the sorted values to the original stack.
        while (!temporary.isEmpty()) {
            input.push(temporary.pop());
        }
        return input;
    }

    public static void main(String[] args) {
        Stack<Integer> values = new Stack<>();
        values.push(3);
        values.push(1);
        values.push(2);

        sortStack(values);
        System.out.println("Sorted stack (bottom to top): " + values);
        System.out.println("Smallest value at top: " + values.peek());
    }
}
