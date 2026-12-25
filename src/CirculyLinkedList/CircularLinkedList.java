package CirculyLinkedList;

public class CircularLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 13: Insert a node at a specific position
    public static Node insert(Node head, int data, int position) {
        if (position < 0) {
            return head;
        }

        Node newNode = new Node(data);

        if (head == null) {
            if (position == 0) {
                newNode.next = newNode;
                return newNode;
            }

            return head;
        }

        if (position == 0) {
            Node tail = head;

            while (tail.next != head) {
                tail = tail.next;
            }

            newNode.next = head;
            tail.next = newNode;

            return newNode;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {
            current = current.next;

            if (current == head) {
                return head;
            }
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }

    // Question 14: Delete a node from a specific position
    public static Node delete(Node head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {

            if (head.next == head) {
                return null;
            }

            Node tail = head;

            while (tail.next != head) {
                tail = tail.next;
            }

            Node newHead = head.next;
            tail.next = newHead;

            return newHead;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {
            current = current.next;

            if (current.next == head) {
                return head;
            }
        }

        if (current.next == head) {
            return head;
        }

        current.next = current.next.next;

        return head;
    }

    // Question 15: Search for an element
    public static int search(Node head, int value) {
        if (head == null) {
            return -1;
        }

        Node current = head;
        int position = 0;

        do {
            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;

        } while (current != head);

        return -1;
    }

    // Question 16: Split circular linked list into two halves
    public static Node[] split(Node head) {
        if (head == null) {
            return new Node[]{null, null};
        }

        if (head.next == head) {
            return new Node[]{head, null};
        }

        Node slow = head;
        Node fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        if (fast.next.next == head) {
            fast = fast.next;
        }

        Node secondHead = slow.next;

        slow.next = head;
        fast.next = secondHead;

        return new Node[]{head, secondHead};
    }

    // Print circular linked list
    public static void printList(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;

        } while (current != head);

        System.out.println("(back to head)");
    }

    // Add a node to the end
    public static Node addLast(Node head, int data) {
        Node newNode = new Node(data);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node current = head;

        while (current.next != head) {
            current = current.next;
        }

        current.next = newNode;
        newNode.next = head;

        return head;
    }
}
