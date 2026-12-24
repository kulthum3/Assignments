package Assignment_1;

public class DoublyLinkedListQuestions {

    // Node class for Doubly Linked List
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head;
    Node tail;

    // Helper method to add elements at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Question 11: Write a function to traverse a doubly linked list in reverse and print all the elements
    public void traverseReverse() {
        if (tail == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedListQuestions dll = new DoublyLinkedListQuestions();
        dll.addLast(10);
        dll.addLast(20);
        dll.addLast(30);
        dll.addLast(40);

        // Test Question 11
        System.out.println("--- Question 11: Reverse Traversal of Doubly Linked List ---");
        dll.traverseReverse();
    }
}