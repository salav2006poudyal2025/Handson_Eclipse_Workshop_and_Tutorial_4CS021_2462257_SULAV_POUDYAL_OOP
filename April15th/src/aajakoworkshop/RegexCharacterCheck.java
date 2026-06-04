//15.	Write a Java program to check whether a string contains only a certain set of characters (in this case a-z, A-Z and 0-9).
package aajakoworkshop;
import java.util.Scanner;

public class RegexCharacterCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Check if the string matches the pattern
        if (input.matches("[a-zA-Z0-9]+")) {
            System.out.println("The string contains only letters and digits.");
        } else {
            System.out.println("The string contains other characters as well.");
        }

        scanner.close();
    }
}
