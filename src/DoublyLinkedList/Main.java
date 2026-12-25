
package DoublyLinkedList;

public class Main {

    public static void main(String[] args) {

        DoublyLinkedList.Node head = null;

        head = DoublyLinkedList.addLast(head, 10);
        head = DoublyLinkedList.addLast(head, 20);
        head = DoublyLinkedList.addLast(head, 20);
        head = DoublyLinkedList.addLast(head, 30);
        head = DoublyLinkedList.addLast(head, 40);
        head = DoublyLinkedList.addLast(head, 30);


        // Question 10: Remove duplicates
        System.out.println("Question 10: Remove Duplicates");

        head = DoublyLinkedList.removeDuplicates(head);

        DoublyLinkedList.printList(head);


        // Question 11: Reverse traversal
        System.out.println("\nQuestion 11: Reverse Traversal");

        DoublyLinkedList.printReverse(head);


        // Question 12: Search for an element
        System.out.println("\nQuestion 12: Search");

        int position = DoublyLinkedList.search(head, 30);

        System.out.println("Position: " + position);
    }
}
