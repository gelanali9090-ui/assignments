package assignment_1;

import java.util.PriorityQueue;

public class Question4_PriorityQueueSmallestFirst {
    // Assignment 2 - Question 4: Dequeue the smallest element first.
    public static void main(String[] args) {
        // Java's default PriorityQueue orders Integer values from smallest to largest.
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        priorityQueue.offer(5);

        System.out.println("Dequeue order (smallest first):");
        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }
    }
}
