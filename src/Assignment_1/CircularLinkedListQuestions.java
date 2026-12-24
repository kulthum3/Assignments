package Assignment_1;

public class CircularLinkedListQuestions {

    // Node class for Circular Linked List
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;
    Node tail;
    int size = 0;

    // Helper method to print the circular list
    public void printList() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head: " + head.data + ")");
    }

    // Question 13: Write a function to insert a node at a specific position in a circular linked list
    public void insertAtPosition(int data, int position) {
        if (position < 0 || position > size) {
            System.out.println("Invalid position.");
            return;
        }

        Node newNode = new Node(data);

        // Case 1: Empty list
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        }
        // Case 2: Insert at the beginning (position 0)
        else if (position == 0) {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
        // Case 3: Insert at the end
        else if (position == size) {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        // Case 4: Insert in the middle
        else {
            Node temp = head;
            for (int i = 0; i < position - 1; i++) {
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
        }
        size++;
    }

    // Question 15: Write a function to search for an element in a circular linked list
    public int search(int target) {
        if (head == null) {
            return -1;
        }
        Node temp = head;
        int position = 0;
        do {
            if (temp.data == target) {
                return position;
            }
            temp = temp.next;
            position++;
        } while (temp != head);

        return -1; // Not found
    }

    public static void main(String[] args) {
        CircularLinkedListQuestions cll = new CircularLinkedListQuestions();

        // Test Question 13
        System.out.println("--- Question 13: Insert at Specific Position ---");
        cll.insertAtPosition(10, 0); // [10]
        cll.insertAtPosition(30, 1); // [10, 30]
        cll.insertAtPosition(20, 1); // [10, 20, 30]
        cll.insertAtPosition(40, 3); // [10, 20, 30, 40]
        cll.printList();

        // Test Question 15
        System.out.println("\n--- Question 15: Search Element ---");
        System.out.println("Position of 20: " + cll.search(20));
        System.out.println("Position of 99: " + cll.search(99));
    }
}