package Assignment_1;

public class SinglyLinkedListQuestions {

    // Node class for Singly Linked List
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    // Helper method to add elements at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Helper method to print the list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Question 5: Write a function to concatenate two linked lists
    public void concatenate(SinglyLinkedListQuestions otherList) {
        if (this.head == null) {
            this.head = otherList.head;
            return;
        }
        Node temp = this.head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = otherList.head;
    }

    // Question 7: Write a function to search for element in singly linked list and return its position
    public int search(int target) {
        Node temp = head;
        int position = 0;
        while (temp != null) {
            if (temp.data == target) {
                return position;
            }
            temp = temp.next;
            position++;
        }
        return -1; // Not found
    }

    // Question 9: Write a function to remove at specific position from singly linked list
    public void removeAtPosition(int position) {
        if (head == null || position < 0) {
            System.out.println("Invalid position or empty list.");
            return;
        }
        if (position == 0) {
            head = head.next;
            return;
        }
        Node temp = head;
        for (int i = 0; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Position out of range.");
            return;
        }
        temp.next = temp.next.next;
    }

    public static void main(String[] args) {
        SinglyLinkedListQuestions list1 = new SinglyLinkedListQuestions();
        list1.addLast(10);
        list1.addLast(20);
        list1.addLast(30);

        SinglyLinkedListQuestions list2 = new SinglyLinkedListQuestions();
        list2.addLast(40);
        list2.addLast(50);

        // Test Question 5
        System.out.println("--- Question 5: Concatenate Two Linked Lists ---");
        list1.concatenate(list2);
        list1.printList();

        // Test Question 7
        System.out.println("\n--- Question 7: Search Element ---");
        System.out.println("Position of 30: " + list1.search(30));
        System.out.println("Position of 99: " + list1.search(99));

        // Test Question 9
        System.out.println("\n--- Question 9: Remove at Position 2 ---");
        list1.removeAtPosition(2);
        list1.printList();
    }
}