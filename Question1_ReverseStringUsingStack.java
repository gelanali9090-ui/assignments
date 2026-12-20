package assignment_1;

import java.util.Stack;

public class Question1_ReverseStringUsingStack {
    // Assignment 2 - Question 1: Reverse a string using Stack.
    public static String reverseString(String input) {
        Stack<Character> stack = new Stack<>();

        // Push every character onto the stack.
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Pop characters: Stack follows LIFO, so the order is reversed.
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        String word = "HELLO";
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reverseString(word));
    }
}
