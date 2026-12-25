
package SinglyLinkedList;

public class SinglyLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 5: Concatenate two linked lists
    public static Node concatenate(Node first, Node second) {
        if (first == null) {
            return second;
        }

        Node current = first;

        while (current.next != null) {
            current = current.next;
        }

        current.next = second;

        return first;
    }

    // Question 6: Rotate a linked list to the right by k places
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        tail.next = head;

        int steps = length - k;
        Node newTail = head;

        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Question 7: Search and return the position
    public static int search(Node head, int value) {
        Node current = head;
        int position = 0;

        while (current != null) {
            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }

    // Question 8: Find the index of a data value
    public static int findIndex(Node head, int value) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (current.data == value) {
                return index;
            }

            current = current.next;
            index++;
        }

        return -1;
    }

    // Question 9: Remove a node at a specific position
    public static Node removeAtPosition(Node head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            return head.next;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {
            if (current.next == null) {
                return head;
            }

            current = current.next;
        }

        if (current.next == null) {
            return head;
        }

        current.next = current.next.next;

        return head;
    }

    // Print linked list
    public static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Create a linked list from values
    public static Node createList(int... values) {
        Node head = null;
        Node tail = null;

        for (int value : values) {
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }
}
