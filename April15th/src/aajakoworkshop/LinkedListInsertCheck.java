//2.	Write a program to insert elements into the linked list at the first and last positions. Also check if the linked list is empty or not.
package aajakoworkshop;
import java.util.LinkedList;

public class LinkedListInsertCheck {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        System.out.println("Is LinkedList empty? " + list.isEmpty());

        list.addFirst("FirstElement");
        list.addLast("LastElement");

        System.out.println("Updated LinkedList: " + list);
    }
}
