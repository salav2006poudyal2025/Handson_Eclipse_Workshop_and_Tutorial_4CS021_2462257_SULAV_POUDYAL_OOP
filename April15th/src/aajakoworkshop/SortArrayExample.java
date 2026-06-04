//12.	Write a program that sorts an array of integers using the sort() method. Also try sorting in reverse order
package aajakoworkshop;
import java.util.Arrays;
import java.util.Collections;

public class SortArrayExample {
    public static void main(String[] args) {
        Integer[] numbers = {5, 2, 9, 1, 7, 6};

        // Sorting in ascending order
        Arrays.sort(numbers);
        System.out.println("Sorted in ascending order:");
        System.out.println(Arrays.toString(numbers));

        // Sorting in descending (reverse) order
        Arrays.sort(numbers, Collections.reverseOrder());
        System.out.println("Sorted in descending order:");
        System.out.println(Arrays.toString(numbers));
    }
}
