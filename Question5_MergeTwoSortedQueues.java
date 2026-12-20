package assignment_1;

import java.util.LinkedList;
import java.util.Queue;

public class Question5_MergeTwoSortedQueues {
    // Assignment 2 - Question 5: Merge two sorted queues into one sorted queue.
    // The two input queues are consumed (they become empty).
    public static Queue<Integer> mergeSortedQueues(
            Queue<Integer> first, Queue<Integer> second) {

        Queue<Integer> merged = new LinkedList<>();

        // Compare the front values and move the smaller one to the result.
        while (!first.isEmpty() && !second.isEmpty()) {
            if (first.peek() <= second.peek()) {
                merged.offer(first.poll());
            } else {
                merged.offer(second.poll());
            }
        }

        // Copy any remaining values.
        while (!first.isEmpty()) {
            merged.offer(first.poll());
        }
        while (!second.isEmpty()) {
            merged.offer(second.poll());
        }
        return merged;
    }

    public static void main(String[] args) {
        Queue<Integer> first = new LinkedList<>();
        Queue<Integer> second = new LinkedList<>();

        first.add(1);
        first.add(3);
        first.add(5);

        second.add(2);
        second.add(4);
        second.add(6);

        Queue<Integer> result = mergeSortedQueues(first, second);
        System.out.println("Merged sorted queue: " + result);
    }
}
