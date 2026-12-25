
package SinglyLinkedList;

public class Main {

    public static void main(String[] args) {

        // Question 5: Concatenate two lists
        SinglyLinkedList.Node list1 =
                SinglyLinkedList.createList(10, 20, 30);

        SinglyLinkedList.Node list2 =
                SinglyLinkedList.createList(40, 50);

        System.out.println("Question 5: Concatenate");

        SinglyLinkedList.Node combined =
                SinglyLinkedList.concatenate(list1, list2);

        SinglyLinkedList.printList(combined);


        // Question 6: Rotate right by k places
        System.out.println("\nQuestion 6: Rotate Right");

        SinglyLinkedList.Node list3 =
                SinglyLinkedList.createList(10, 20, 30, 40, 50);

        list3 = SinglyLinkedList.rotateRight(list3, 2);

        SinglyLinkedList.printList(list3);


        // Question 7: Search and return position
        System.out.println("\nQuestion 7: Search");

        System.out.println(
                SinglyLinkedList.search(list3, 30));


        // Question 8: Find index
        System.out.println("\nQuestion 8: Find Index");

        System.out.println(
                SinglyLinkedList.findIndex(list3, 40));


        // Question 9: Remove at position
        System.out.println("\nQuestion 9: Remove at Position");

        list3 = SinglyLinkedList.removeAtPosition(list3, 1);

        SinglyLinkedList.printList(list3);
    }
}
