//3.	Rotate the elements of an ArrayList to the right by a given number of positions. 
//For example, if the ArrayList is [1, 2, 3, 4, 5] and you rotate it by 2 positions, the result should be [4, 5, 1, 2, 3].
package aajakoworkshop;
import java.util.ArrayList;
import java.util.Collections;
public class RotateArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5);

        int k = 2;  

        Collections.rotate(list, k);

        System.out.println("Rotated ArrayList: " + list);
    }
}
