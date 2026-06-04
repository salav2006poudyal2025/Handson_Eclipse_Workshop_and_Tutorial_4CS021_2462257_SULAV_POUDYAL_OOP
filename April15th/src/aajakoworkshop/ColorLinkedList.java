//4.	Write a program to declare a linkedList, colors to store String. Insert five colors into the linked list. 
//a.	Iterate and print all the colors.
//b.	Check if “Red” exists in the linkedList or not.
//c.	Shuffle the elements of the list and print them.
//d.	Print the LinkedList in ascending order
package aajakoworkshop;
import java.util.*;
public class ColorLinkedList {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>();
        Collections.addAll(colors, "Red", "Blue", "Green", "Yellow", "Purple");

        // Iterate and print
        System.out.println("Colors in LinkedList:");
        for (String color : colors) {
            System.out.println(color);
        }

        // Check for "Red"
        if (colors.contains("Red")) {
            System.out.println("Red is present in the list.");
        } else {
            System.out.println("Red is not in the list.");
        }

        // Shuffle elements
        Collections.shuffle(colors);
        System.out.println("Shuffled Colors: " + colors);

        // Sort in ascending order
        Collections.sort(colors);
        System.out.println("Sorted Colors: " + colors);
    }
}
