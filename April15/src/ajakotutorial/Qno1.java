package ajakotutorial;
import java.util.ArrayList;
public class Qno1 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        
        al.add("yumika");
        al.add("basanti");
        al.add("ram");
        al.add("salav");
        al.add("sulav");
        
        System.out.println("print: " + al);
        
        al.remove(0);
        System.out.println("after remove(0): " + al);
        
        System.out.println("size(): " + al.size());
        
        System.out.println("get(): " + al.get(1));        
        System.out.println("contains: " + al.contains("salav"));        
        al.clear();
        System.out.println("clear(): " + al);
    }
}