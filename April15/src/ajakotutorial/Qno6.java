package ajakotutorial;
import java.util.Stack;
public class Qno6 {

    public static void main(String[] args) {
        Stack<Character> stack = new Stack<>();

        stack.push('A');
        stack.push('B');
        stack.push('C');

        System.out.println("Elements in the stack: " + stack);

        System.out.println("peek(): " + stack.peek());

        stack.pop();
        System.out.println("After pop: " + stack);

        System.out.println("empty(): " + stack.empty());

        stack.add('D');
        stack.push('E');

        System.out.println("New Stack: " + stack);

        int position = stack.search('D');
        System.out.println("search(D): " + position);
    }
}