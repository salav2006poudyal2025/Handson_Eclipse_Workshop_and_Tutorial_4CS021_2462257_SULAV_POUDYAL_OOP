package aajakoworkshop;
import java.util.HashSet;
import java.util.Set;
public class AnimalSetOperations {
    public static void main(String[] args) {
    	
        Set<String> set1 = new HashSet<>();
        set1.add("Dog");
        set1.add("Cat");
        set1.add("Elephant");
        set1.add("Lion");

        Set<String> set2 = new HashSet<>();
        set2.add("Cat");
        set2.add("Giraffe");
        set2.add("Dog");
        set2.add("Monkey");

        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);

        Set<String> unionSet = performUnion(set1, set2);
        Set<String> intersectionSet = performIntersection(set1, set2);
        Set<String> differenceSet = performDifference(set1, set2);

        System.out.println("\nUnion of Set1 and Set2: " + unionSet);
        System.out.println("Intersection of Set1 and Set2: " + intersectionSet);
        System.out.println("Difference of Set1 from Set2: " + differenceSet);
    }

    public static Set<String> performUnion(Set<String> set1, Set<String> set2) {
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        return union;
    }

    public static Set<String> performIntersection(Set<String> set1, Set<String> set2) {
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        return intersection;
    }

    public static Set<String> performDifference(Set<String> set1, Set<String> set2) {
        Set<String> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        return difference;
    }
}
