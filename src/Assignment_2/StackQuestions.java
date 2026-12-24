package Assignment_2;

import java.util.Stack;

public class StackQuestions {

    // Question 1: Write a function to reverse a string using Stack
    public static String reverseString(String input) {
        Stack<Character> stack = new Stack<>();

        // 1. Push all characters onto the stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // 2. Pop all characters to build the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }

    // Question 2: Write a function to sort a stack using only another Stack
    public static Stack<Integer> sortStack(Stack<Integer> inputStack) {
        Stack<Integer> tempStack = new Stack<>();

        while (!inputStack.isEmpty()) {
            // Pop the top element from the original stack
            int current = inputStack.pop();

            // Move elements from tempStack back to inputStack if they are greater than current
            while (!tempStack.isEmpty() && tempStack.peek() > current) {
                inputStack.push(tempStack.pop());
            }

            // Push current into its correct sorted position
            tempStack.push(current);
        }

        return tempStack;
    }

    public static void main(String[] args) {
        // Test Question 1
        System.out.println("--- Question 1: Reverse String using Stack ---");
        String text = "DataStructures";
        System.out.println("Original: " + text);
        System.out.println("Reversed: " + reverseString(text));

        // Test Question 2
        System.out.println("\n--- Question 2: Sort Stack using another Stack ---");
        Stack<Integer> numbers = new Stack<>();
        numbers.push(34);
        numbers.push(3);
        numbers.push(31);
        numbers.push(98);
        numbers.push(23);

        System.out.println("Original Stack: " + numbers);
        Stack<Integer> sorted = sortStack(numbers);
        System.out.println("Sorted Stack:   " + sorted);
    }
}