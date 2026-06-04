//8.	Implement a TreeSet to store unique names in alphabetical order.
package aajakoworkshop;
import java.util.TreeSet;
public class UniqueNameSet {
    public static void main(String[] args) {
        TreeSet<String> nameSet = new TreeSet<>();

        nameSet.add("Sangya");
        nameSet.add("Dina");
        nameSet.add("Chotu");
        nameSet.add("Bhim");
        nameSet.add("Basanti"); 

        System.out.println("Names in alphabetical order:");
        for (String name : nameSet) {
            System.out.println(name);
        }
    }
}
