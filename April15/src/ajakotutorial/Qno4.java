package ajakotutorial;
import java.util.LinkedList;
public class Qno4 {
    public static void main(String[] args) {
        LinkedList<Float> linklist = new LinkedList<>();

        linklist.add(1.5f);  
        linklist.add(2.0f);
        linklist.add(2f);    
        linklist.add(2.5f);
        linklist.add(3.0f);

        System.out.println("Original LinkedList: " + linklist);

        linklist.addFirst(1.0f);
        linklist.addLast(3.5f);
        System.out.println("After addFirst() and addLast(): " + linklist);

        System.out.println("First element: " + linklist.getFirst());
        System.out.println("Last element: " + linklist.getLast());

        System.out.println("Removed first element: " + linklist.removeFirst());
        System.out.println("Removed last element: " + linklist.removeLast());

        System.out.println("Is LinkedList empty? " + linklist.isEmpty());

        System.out.println("Final LinkedList: " + linklist);
    }
}
