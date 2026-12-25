
package CirculyLinkedList;

public class Main {

    public static void main(String[] args) {

        CircularLinkedList.Node head = null;

        head = CircularLinkedList.addLast(head, 10);
        head = CircularLinkedList.addLast(head, 20);
        head = CircularLinkedList.addLast(head, 30);
        head = CircularLinkedList.addLast(head, 40);
        head = CircularLinkedList.addLast(head, 50);


        // Question 13: Insert at a specific position
        System.out.println("Question 13: Insert");

        head = CircularLinkedList.insert(head, 15, 1);

        CircularLinkedList.printList(head);


        // Question 14: Delete at a specific position
        System.out.println("\nQuestion 14: Delete");

        head = CircularLinkedList.delete(head, 2);

        CircularLinkedList.printList(head);


        // Question 15: Search for an element
        System.out.println("\nQuestion 15: Search");

        int position = CircularLinkedList.search(head, 40);

        System.out.println("Position: " + position);


        // Question 16: Split into two halves
        System.out.println("\nQuestion 16: Split");

        CircularLinkedList.Node[] halves =
                CircularLinkedList.split(head);

        System.out.print("First Half: ");
        CircularLinkedList.printList(halves[0]);

        System.out.print("Second Half: ");
        CircularLinkedList.printList(halves[1]);
    }
}
