//6.	Write a program that reverses the order of words in a sentence using a Stack. 
//		For example, if the input is "Hello World", the output should be "World Hello".
package aajakoworkshop;
import java.util.Stack;
public class ReverseSentence {
	    public static void main(String[] args) {
	        String sentence = "Hello World";
	        String[] words = sentence.split(" ");
	        Stack<String> stack = new Stack<>();

	        for (String word : words) {
	            stack.push(word);
	        }

	        System.out.print("Reversed Sentence: ");
	        while (!stack.isEmpty()) {
	            System.out.print(stack.pop() + " ");
	        }
	    }
	}
