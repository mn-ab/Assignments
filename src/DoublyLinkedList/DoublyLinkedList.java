
package DoublyLinkedList;

public class DoublyLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Question 10: Remove duplicates from a doubly linked list
    public static Node removeDuplicates(Node head) {
        Node current = head;

        while (current != null) {
            Node runner = current.next;

            while (runner != null) {
                if (runner.data == current.data) {

                    Node duplicate = runner;

                    if (duplicate.prev != null) {
                        duplicate.prev.next = duplicate.next;
                    }

                    if (duplicate.next != null) {
                        duplicate.next.prev = duplicate.prev;
                    }

                    runner = duplicate.next;

                } else {
                    runner = runner.next;
                }
            }

            current = current.next;
        }

        return head;
    }

    // Question 11: Traverse the list in reverse
    public static void printReverse(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        // Move to the last node
        while (current.next != null) {
            current = current.next;
        }

        // Print backwards
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }

    // Question 12: Search for an element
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

    // Add a node to the end
    public static Node addLast(Node head, int data) {
        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        newNode.prev = current;

        return head;
    }

    // Print list forwards
    public static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }
}
