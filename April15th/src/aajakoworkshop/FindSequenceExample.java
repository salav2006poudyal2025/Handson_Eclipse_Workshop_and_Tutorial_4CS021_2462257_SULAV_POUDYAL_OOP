//16.	Write a Java program to find the sequence of one upper case letter followed by lower case letters. z
package aajakoworkshop;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;

public class FindSequenceExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Define the regex pattern
        Pattern pattern = Pattern.compile("[A-Z][a-z]+");
        Matcher matcher = pattern.matcher(input);

        System.out.println("Sequences found:");
        boolean found = false;
        while (matcher.find()) {
            System.out.println(matcher.group());
            found = true;
        }

        if (!found) {
            System.out.println("No matching sequence found.");
        }

        scanner.close();
    }
}

