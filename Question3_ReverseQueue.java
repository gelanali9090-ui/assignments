package assignment_1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Question3_ReverseQueue {
    // Assignment 2 - Question 3: Reverse the order of elements in a queue.
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        // Remove from the queue and push onto the stack.
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        // Pop from the stack and add back to the queue.
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> numbers = new LinkedList<>();
        numbers.offer(1);
        numbers.offer(2);
        numbers.offer(3);
        numbers.offer(4);

        System.out.println("Before: " + numbers);
        reverseQueue(numbers);
        System.out.println("After:  " + numbers);
    }
}
