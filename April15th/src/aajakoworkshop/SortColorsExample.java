//13.	Write a program that sorts an array  list of strings of colors using the sort() method. Also try sorting in reverse order.
package aajakoworkshop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortColorsExample {
    public static void main(String[] args) {
        List<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Orange");
        // Sorting in ascending (alphabetical) order
        Collections.sort(colors);
        System.out.println("Colors sorted in ascending order:");
        System.out.println(colors);
        // Sorting in descending (reverse alphabetical) order
        Collections.sort(colors, Collections.reverseOrder());
        System.out.println("Colors sorted in descending order:");
        System.out.println(colors);
    }
}
