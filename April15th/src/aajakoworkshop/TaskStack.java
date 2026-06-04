//5.	Create a Stack to manage a sequence of tasks. Implement the following operations:
//a.	Push the tasks "Read", "Write", and "Code" onto the stack.
//b.	Pop a task from the stack.
//c.	Push tasks "Debug" and "Test" onto the stack.
//d.	Peek at the top task without removing it.
//e.	Print the stack
package aajakoworkshop;
import java.util.Stack;
public class TaskStack {
    public static void main(String[] args) {
        Stack<String> tasks = new Stack<>();
        tasks.push("Read");
        tasks.push("Write");
        tasks.push("Code");
        tasks.pop();
        tasks.push("Debug");
        tasks.push("Test");
        System.out.println("Top Task: " + tasks.peek());
        System.out.println("Current Stack: " + tasks);
    }
}