package Assignment_2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueQuestions {

    // Question 3: Write a function to reverse the order of elements in a queue
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        // 1. Move all elements from queue to stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        // 2. Move all elements back from stack to queue (now reversed)
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    // Question 5: Write a function to merge two sorted queues into a single sorted queue
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();

        // Compare front elements of both queues and add the smaller one
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.add(q1.poll());
            } else {
                merged.add(q2.poll());
            }
        }

        // Add remaining elements from q1 (if any)
        while (!q1.isEmpty()) {
            merged.add(q1.poll());
        }

        // Add remaining elements from q2 (if any)
        while (!q2.isEmpty()) {
            merged.add(q2.poll());
        }

        return merged;
    }

    public static void main(String[] args) {
        // Test Question 3
        System.out.println("--- Question 3: Reverse Queue ---");
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println("Original Queue: " + queue);
        reverseQueue(queue);
        System.out.println("Reversed Queue: " + queue);

        // Test Question 5
        System.out.println("\n--- Question 5: Merge Two Sorted Queues ---");
        Queue<Integer> q1 = new LinkedList<>();
        q1.add(1);
        q1.add(3);
        q1.add(5);

        Queue<Integer> q2 = new LinkedList<>();
        q2.add(2);
        q2.add(4);
        q2.add(6);

        System.out.println("Queue 1: " + q1);
        System.out.println("Queue 2: " + q2);
        Queue<Integer> mergedQueue = mergeSortedQueues(q1, q2);
        System.out.println("Merged Sorted Queue: " + mergedQueue);
    }
}