//14.	Write a program to initialize an ArrayList with a set of integers. Implement a binary search algorithm to find a particular integer.
package aajakoworkshop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySearchExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(34);
        numbers.add(12);
        numbers.add(78);
        numbers.add(5);
        numbers.add(23);

        Collections.sort(numbers);
        System.out.println("Sorted List: " + numbers);

        int target = 23;

        int index = binarySearch(numbers, target);

        if (index != -1) {
            System.out.println(target + " found at index " + index);
        } else {
            System.out.println(target + " not found in the list.");
        }
    }

    public static int binarySearch(List<Integer> list, int target) {
        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midValue = list.get(mid);

            if (midValue == target) {
                return mid;
            } else if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1; // not found
    }
}
